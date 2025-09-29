package vn.com.techzone.controller.customer;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import lombok.extern.slf4j.Slf4j;
import vn.com.techzone.model.dto.CartDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Products;
import vn.com.techzone.repository.AccountRepository;
import vn.com.techzone.service.CartService;

@Controller
@Slf4j
@RequestMapping("/cart")
public class CartController {
	@Autowired
	private CartService cartService;
	
	@Autowired
	private AccountRepository accountRepository;
	
	@GetMapping("")
	public String home(Model model) {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();
			
			Accounts accounts = accountRepository.findByUsername(username);
			
			List<CartDTO> cart = cartService.findAllByUsername(accounts);
			model.addAttribute("cart", cart);
			
			BigDecimal total = cartService.calculateTotal(accounts);
	        model.addAttribute("total", total);

			log.info("[CartController][home] [response] Show all");
		} catch (Exception e) {
			log.error("[CartController][home] [error] {}", e.getMessage(), e);
		}

	    return "cart/index";
	}
	
	@PostMapping ("/buy/{id}")
	public String buy(@PathVariable("id") Long id, Model model) {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName(); //Get the logged in account to put in cart
			
			Accounts accounts = accountRepository.findByUsername(username);
			
			List<CartDTO> cart = cartService.buy(id, accounts); //Filter carts by username
			model.addAttribute("cart", cart);

			log.info("[CartController][buy] [response] Buy Successfully!");
		} catch (Exception e) {
			log.error("[CartController][buy] [error] {}", e.getMessage(), e);
		}

		return "redirect:/cart";
	}
	
	@PostMapping("/update/{id}")

	public String update(
			@PathVariable("id") Long id, 
			Model model,
			@RequestParam("quantity") Integer quantity
	) {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	        String username = authentication.getName();

	        Accounts accounts = accountRepository.findByUsername(username);
			
	        List<CartDTO> cart = cartService.update(id, accounts, quantity);
	        model.addAttribute("cart", cart);

	        model.addAttribute("message", "Cập nhật thành công!");
			log.info("[CartController][update] [response] Update Successfully!");
		} catch (Exception e) {
			log.error("[CartController][update] [error] {}", e.getMessage(), e);
		}

		return "redirect:/cart";
	}
	
	@GetMapping("/remove/{id}")
	public String remove(@PathVariable("id") Long id, Model model) {
		try {
			List<CartDTO> cart = cartService.remove(id);
			model.addAttribute("cart", cart);

			model.addAttribute("message", "Xóa thành công!");
			log.info("[CartController][remove] [response] Remove Successfully!");
		} catch (Exception e) {
			log.error("[CartController][remove] [error] {}", e.getMessage(), e);
		}

		return "redirect:/cart";
	}
}
