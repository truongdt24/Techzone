package vn.com.techzone.controller.customer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.com.techzone.model.dto.CartDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Cart;
import vn.com.techzone.model.entity.Orders;
import vn.com.techzone.model.entity.Payments;
import vn.com.techzone.repository.AccountRepository;
import vn.com.techzone.service.AccountService;
import vn.com.techzone.service.CartService;
import vn.com.techzone.service.OrderService;
import vn.com.techzone.service.PaymentService;

import java.util.Comparator;
import java.util.List;

@Controller
@Slf4j
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private CartService cartService;

    @Autowired
    private PaymentService paymentService;

    @GetMapping("")
    public String home(Model model) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();

            Accounts accounts = accountService.findByUsername(username);

            List<Orders> orders = orderService.findByAccount(accounts);
            model.addAttribute("orders", orders);

            log.info("[OrderController][home] [response] Find All Successfully!");
        } catch (Exception e) {
            log.error("[OrderController][home] [error] {}", e.getMessage(), e);
        }

        return "order/index";
    }

    @GetMapping("/buy")
    public String buy(Model model, RedirectAttributes redirectAttributes) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();

            Accounts account = accountService.findByUsername(username);

            List<CartDTO> cart = cartService.findAllByUsername(account);
            if(cart.isEmpty()) {
                redirectAttributes.addFlashAttribute("fail", "Your cart is empty!");
            }

            List<Payments> payments = paymentService.findByAccount(account);

            Payments payment = payments.stream()
                    .max(Comparator.comparing(Payments::getDate)) // Chọn thanh toán mới nhất
                    .orElseThrow(() -> new IllegalArgumentException("No valid payment found"));
            orderService.save(account, payment);

            redirectAttributes.addFlashAttribute("success", "Purchase successful!");
            log.info("[OrderController][buy] [response] Buy Successfully!");
        } catch (Exception e) {
            log.error("[OrderController][buy] [error] {}", e.getMessage(), e);
        }

        return "redirect:/order";
    }

    @PostMapping("/remove/{id}")
    public String remove(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();

            Accounts account = accountService.findByUsername(username);

            orderService.remove(account, id);

            redirectAttributes.addFlashAttribute("success", "Remove successfully!");
            log.info("[OrderController][remove] [response] Remove Successfully!");
        } catch (Exception e) {
            log.error("[OrderController][remove] [error] {}", e.getMessage(), e);
        }

        return "redirect:/order";
    }
}
