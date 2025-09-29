package vn.com.techzone.controller.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.com.techzone.model.dto.AccountDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.service.AccountService;
import vn.com.techzone.service.SignUpService;

import java.util.List;
import java.util.Optional;

@Controller
@Slf4j
@RequestMapping("/sign-up")
public class SignUpController {
    @Autowired
    private SignUpService signUpService;

    @Autowired
    private AccountService accountService;

    @GetMapping("")
    public String index() {
        return "/security/sign-up";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute("accounts") Accounts accounts,
            @RequestParam("username") String username,
            Model model
    ) {
        try {
            Optional<Accounts> optional = accountService.findById(username);
            if(optional.isPresent()) {
                model.addAttribute("fail", "Username already exists. Please choose another one!");
                return "security/sign-up";
            }
            List<AccountDTO> list = signUpService.add(accounts);
            model.addAttribute("success", "Sign Up Successfully!");

            log.info("[SignUpController][add] [response] Sign Up Successfully!");
        } catch (Exception e) {
            log.error("[SignUpController][add] [error] {}", e.getMessage(), e);
        }

        return "security/sign-up";
    }
}
