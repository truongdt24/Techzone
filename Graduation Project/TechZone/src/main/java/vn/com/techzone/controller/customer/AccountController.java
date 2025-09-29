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
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.repository.AccountRepository;
import vn.com.techzone.service.AccountService;

import java.util.Optional;

@Controller
@Slf4j
@RequestMapping("/account")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @GetMapping("")
    public String home(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Accounts accounts = accountService.findByUsername(username);

        model.addAttribute("accounts", accounts);

        return "account/detail";
    }

    @PostMapping("/update")
    public String update(
            Model model,
            RedirectAttributes redirectAttributes,
            @RequestParam("username") String username,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email
    ) {
        Accounts account = accountService.findByUsername(username);

        if (account != null) {
            account.setPhone(phone);
            account.setEmail(email);
            accountService.save(account);
        }

        redirectAttributes.addFlashAttribute("message", "Update Successfully!");
        return "redirect:/account";
    }
}
