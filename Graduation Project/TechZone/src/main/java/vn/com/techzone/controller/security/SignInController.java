package vn.com.techzone.controller.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.Collection;

@Controller
@Slf4j
@RequestMapping("/sign-in")
public class SignInController {
    @GetMapping("")
    public String login(Model model) {
        return "security/sign-in";
    }

    @GetMapping("/success")
    public String loginSuccess(Model model, Principal principal) {
        try {
            model.addAttribute("message", "Sign in successfully!");
        } catch (Exception e) {
            log.error("[LoginController][loginSuccess] [error] {}", e.getMessage(), e);
        }

        return "redirect:/product";
    }

    @GetMapping("/fail")
    public String loginFail(Model model) {
        try {
            model.addAttribute("message", "Wrong account or password!");
        } catch (Exception e) {
            log.error("[LoginController][loginFail] [error] {}", e.getMessage(), e);
        }

        return "security/sign-in";
    }

    @GetMapping("/unauthoried")
    public String unauthoried(Model model) {
        model.addAttribute("message", "No access!");

        return "security/sign-in";
    }
}
