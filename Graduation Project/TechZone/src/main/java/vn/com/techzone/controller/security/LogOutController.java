package vn.com.techzone.controller.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j
@RequestMapping("/logout")
public class LogOutController {
    @GetMapping("")
    public String logout() {
        return "redirect:/sign-in";
    }

    @GetMapping("/success")
    public String logoutSuccess() {
        try {
            log.info("[LogOutController][logoutSuccess] [response] Log Out Successfully!");
        } catch (Exception e) {
            log.error("[LogOutController][logoutSuccess] [error] {}", e.getMessage(), e);
        }

        return "redirect:/sign-in";
    }
}

