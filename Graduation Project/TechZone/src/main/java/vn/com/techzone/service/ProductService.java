package vn.com.techzone.service;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import jdk.jfr.Category;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.com.techzone.model.dto.ProductDTO;
import vn.com.techzone.model.entity.Categories;
import vn.com.techzone.model.entity.Products;
import vn.com.techzone.repository.CategoryRepository;
import vn.com.techzone.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
    private ModelMapper mapper;
	
	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private CategoryRepository categoryRepository;
	
	public ProductDTO convertProductDTO(Products products) {
		return mapper.map(products, ProductDTO.class);
	}
	
	public List<ProductDTO> findAll() {
		return productRepository.findAll().stream()
				.map(this::convertProductDTO)
				.collect(Collectors.toList());
	}

	public List<ProductDTO> findByCategoryId(Long id) {
        return productRepository.findByCategories_Id(id).stream()
        		.map(this::convertProductDTO)
        		.collect(Collectors.toList());
    }

	public ProductDTO findById(Long id) {
		return productRepository.findById(id)
				.map(this::convertProductDTO)
				.orElseThrow(() -> new NoSuchElementException("Product not found with ID: " + id));
	}

	public void save(ProductDTO product) {
		if(product.getId() != null) {
			throw new RuntimeException("Product already exists");
		}

		Products products = new Products();
		products.setName(product.getName());
		products.setPrice(product.getPrice());
		products.setQuantity(product.getQuantity());
		products.setPhoto(product.getPhoto());
		products.setDescription(product.getDescription());
		products.setDate(new Date());

		Categories category = categoryRepository.findById(product.getCategories().getId())
				.orElseThrow(() -> new RuntimeException("Category not found"));
		products.setCategories(category);

		productRepository.save(products);
	}

	public boolean existsByName(String name) {
		return productRepository.existsByName(name);
	}

    public void remove(Long id) {
		productRepository.deleteById(id);
    }

	public ProductDTO update(Long id, ProductDTO product) {
		 Optional<Products> optionalProducts = productRepository.findById(id);

		 if(optionalProducts.isPresent()) {
			 Products products = optionalProducts.get();
			 products.setPrice(product.getPrice());
			 products.setQuantity(product.getQuantity());
			 products.setDescription(product.getDescription());
			 products.setDate(new Date());

			 if(product.getCategories() != null) {
				 Categories categories = categoryRepository.findById(product.getCategories().getId())
					 .orElseThrow(() -> new RuntimeException("Category not found!"));

				 products.setCategories(categories);
			 }

			 productRepository.save(products);
			 return convertProductDTO(products);
		 } else {
			 throw new RuntimeException("Product not found!");
		 }
	}

	public List<ProductDTO> findByName(String name) {
		List<Products> products = productRepository.findByNameContainingIgnoreCase(name);
		return products.stream()
				.map(this::convertProductDTO)
				.collect(Collectors.toList());
	}

	public Long getTotalProducts() {
		return productRepository.count();
	}
}
