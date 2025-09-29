package vn.com.techzone.controller.admin;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Authorities;
import vn.com.techzone.model.entity.Roles;
import vn.com.techzone.service.AccountService;
import vn.com.techzone.service.AuthorityService;
import vn.com.techzone.service.RoleService;
import vn.com.techzone.service.UploadService;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@Slf4j
@RequestMapping("/admin/account")
public class AccountAdminController {
    @Autowired
    private AccountService accountService;

    @Autowired
    private AuthorityService authorityService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private UploadService uploadService;

    @GetMapping("")
    public String home(Model model) {
        try {
            List<Accounts> accounts = accountService.findAll();
            model.addAttribute("accounts", accounts);

            Accounts account = new Accounts();
            model.addAttribute("account", account);

            List<Roles> roles = roleService.findAll();
            model.addAttribute("roles", roles);

            List<Authorities> authorities = authorityService.findAll();
            model.addAttribute("authorities", authorities);

            log.info("[AccountAdminController][home] [response] Find all successfully!");
        } catch(Exception ex) {
            log.error("[AccountAdminController][home] [error] {}", ex.getMessage(), ex);
        }

        return "management/account";
    }

    @PostMapping("/update/{username}")
    public String update(
            Model model,
            RedirectAttributes redirectAttributes,
            @RequestParam("role") String roleName,
            @PathVariable("username") String username,
            @ModelAttribute("account") Accounts account
    ) {
        try {
            accountService.update(username, roleName);

            redirectAttributes.addFlashAttribute("success", "Update Account Successfully!");
            log.info("[AccountAdminController][update] [response] Update Account Successfully!");
        } catch (Exception ex) {
            log.error("[AccountAdminController][update] [error] {}", ex.getMessage(), ex);
        }

        return "redirect:/admin/account";
    }

    @GetMapping("/remove/{username}")
    public String remove(
            Model model,
            RedirectAttributes redirectAttributes,
            @PathVariable("username") String username,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        try {
            // Get the log in username
            String loggedInUsername = userDetails.getUsername();

            if(username.equals(loggedInUsername)) {
                redirectAttributes.addFlashAttribute("fail", "You cannot delete your own account while logged in!");
            }

            Accounts accounts = accountService.findByUsername(username);

            String uploadDir = System.getProperty("user.dir") + "/upload/product/";
            String avatarName = accounts.getAvatar();

            if (avatarName != null && !avatarName.equals("user.jpg")) {
                File file = new File(uploadDir + avatarName);
                if (file.exists() && file.isFile()) {
                    if (file.delete()) {
                        log.info("[AccountAdminController][remove] [response] Deleted file: {}", file.getAbsolutePath());
                    } else {
                        log.warn("[AccountAdminController][remove] [warning] Failed to delete file: {}", file.getAbsolutePath());
                    }
                } else {
                    log.warn("[AccountAdminController][remove] [warning] File does not exist: {}", file.getAbsolutePath());
                }
            } else {
                log.info("[AccountAdminController][remove] [response] Avatar is default (user.jpg), not deleting.");
            }

            accountService.remove(username, loggedInUsername);

            redirectAttributes.addFlashAttribute("success", "Remove Account Successfully!");
            log.info("[AccountAdminController][remove] [response] Remove Account Successfully!");
        } catch (Exception ex) {
            log.error("[AccountAdminController][remove] [error] {}", ex.getMessage(), ex);
        }

        return "redirect:/admin/account";
    }

    @GetMapping("/view/{username}")
    public String view(@PathVariable("username") String username, Model model) {
        try {
            Accounts account = accountService.findByUsername(username);
            model.addAttribute("account", account);

            List<Accounts> accounts = accountService.findAll();
            model.addAttribute("accounts", accounts);

            List<Roles> roles = roleService.findAll();
            model.addAttribute("roles", roles);

            List<Roles> accountRoles = account.getAuthorities().stream()
                    .map(authority -> authority.getRoles())
                    .collect(Collectors.toList());
            model.addAttribute("accountRoles", accountRoles);

            log.info("[AccountAdminController][view] [response] Find By Id Successfully!");
        } catch(Exception ex) {
            log.error("[AccountAdminController][view] [error] {}", ex.getMessage(), ex);
        }

        return "management/account";
    }

    @GetMapping("/reset")
    public String reset(Model model) {
        return "redirect:/admin/account";
    }
}
