package vn.com.techzone.controller.customer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.com.techzone.model.dto.CartDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Payments;
import vn.com.techzone.repository.AccountRepository;
import vn.com.techzone.service.AccountService;
import vn.com.techzone.service.CartService;
import vn.com.techzone.service.PaymentService;

import java.math.BigDecimal;
import java.util.List;

@Controller
@Slf4j
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private CartService cartService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private PaymentService paymentService;

    @GetMapping("")
    public String home(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Accounts accounts = accountRepository.findByUsername(username);

        BigDecimal total = cartService.calculateTotal(accounts);
        model.addAttribute("total", total);

        model.addAttribute("accounts", accounts);

        return "order/payment";
    }

    @PostMapping("/buy")
    public String pay(
            @RequestParam(value = "fullname", required = false) String fullname,
            @RequestParam("email") String email,
            @RequestParam("phone") String phone,
            @RequestParam("address") String address,
            @RequestParam("method") String method,
            RedirectAttributes redirectAttributes
    ) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();

            Accounts account = accountService.findByUsername(username);
            fullname = account.getFullname();

            List<CartDTO> cart = cartService.findAllByUsername(account);

            if(cart.isEmpty()) {
                redirectAttributes.addFlashAttribute("fail", "Your cart is empty!");
                return "redirect:/cart";
            }

            BigDecimal totalAmount = cartService.calculateTotal(account);

            paymentService.save(account, fullname, email, phone, address, method);

            redirectAttributes.addFlashAttribute("success", "Payment Successfully!");

            log.info("[PaymentController][pay] [response] Payment Successfully!");
        } catch (Exception e) {
            log.error("[PaymentController][pay] [error] {}", e.getMessage(), e);
        }

        return "redirect:/order/buy";
    }
}
