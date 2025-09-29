package vn.com.techzone.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import vn.com.techzone.model.dto.CartDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Cart;
import vn.com.techzone.model.entity.Products;
import vn.com.techzone.repository.CartRepository;
import vn.com.techzone.repository.ProductRepository;

@Service
@Transactional
public class CartService {
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	public CartDTO convertCartDTO(Cart cart) {
		return mapper.map(cart, CartDTO.class);
	}

	//Find all Cart
	public List<CartDTO> findAllByUsername(Accounts accounts) {
		return cartRepository.findAllByUsername(accounts).stream()
				.map(this::convertCartDTO)
				.collect(Collectors.toList());
	}
	
	//Buy Product
	public List<CartDTO> buy(Long id, Accounts accounts) {
		Optional<Products> optionalProduct = productRepository.findById(id);

		if(optionalProduct.isPresent() && accounts != null) {
			Products products = optionalProduct.get();
			
			if(products.getQuantity() <= 0) throw new RuntimeException("Product is out of stock");
			
			Optional<Cart> optionalCart = cartRepository.findByProductsAndUsername(products, accounts);
			Cart cart;
			
			if(optionalCart.isPresent()) {
				cart = optionalCart.get();
				cart.setQuantity(cart.getQuantity() + 1); 
			} else {
				cart = new Cart();
				cart.setName(products.getName());
				cart.setPrice(products.getPrice());
				cart.setPhoto(products.getPhoto());
				cart.setUsername(accounts);
				cart.setQuantity(1);
				cart.setDate(new Date());
				cart.setProducts(products);
			}

			//Price * Quantity
			cart.setTotal(products.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
			
			//Update Quantity Product
			products.setQuantity(products.getQuantity() - 1);
			productRepository.save(products);
			
			cartRepository.save(cart);
		}
			
		return cartRepository.findAllByUsername(accounts).stream()
                .map(this::convertCartDTO)
                .collect(Collectors.toList());
	}

	//Remove Product
	public List<CartDTO> remove(Long id) {
		Optional<Cart> optional = cartRepository.findById(id);
		
		if(!optional.isPresent()) throw new EntityNotFoundException("Cart with ID: " + id + " not found!");
	
		Cart cart = optional.get();
		Products products = cart.getProducts();
		products.setQuantity(products.getQuantity() + cart.getQuantity());
		
		productRepository.save(products);
		cartRepository.deleteById(id);
		
		return cartRepository.findAll().stream()
				.map(this::convertCartDTO)
				.collect(Collectors.toList());
	}

	//Update Product
	public List<CartDTO> update(Long id, Accounts accounts, Integer quantity) {
		Optional<Cart> optionalCart = cartRepository.findById(id);
		if(!optionalCart.isPresent()) throw new RuntimeException("Cart not found with ID: " + id);
		
		Cart cart = optionalCart.orElse(new Cart());
		Products products = cart.getProducts();
		
		if(quantity > products.getQuantity()) throw new RuntimeException("Not enough stock for this product");
		
		int originalQuantity = cart.getQuantity(); // Lấy số lượng ban đầu trong giỏ hàng
	    int difference = quantity - originalQuantity; // Tính sự thay đổi số lượng
	    
	    
		cart.setQuantity(quantity);
		cart.setTotal(products.getPrice().multiply(BigDecimal.valueOf(quantity)));
				cartRepository.save(cart);
		
		//Update Quantity Product
		products.setQuantity(products.getQuantity() - difference);
	    productRepository.save(products);
			
		return cartRepository.findAllByUsername(accounts).stream()
                .map(this::convertCartDTO)
                .collect(Collectors.toList());
	}

	public void clearCart(Accounts account) {
		List<Cart> cart = cartRepository.findAllByUsername(account);
		cartRepository.deleteAll(cart);
	}
	
	public BigDecimal calculateTotal(Accounts account) {
	    return cartRepository.findAllByUsername(account).stream()
	            .map(cart -> cart.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())))
	            .reduce(BigDecimal.ZERO, BigDecimal::add);
	}
}
