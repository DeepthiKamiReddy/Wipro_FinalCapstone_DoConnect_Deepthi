package com.doconnect.adminservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminRepository adminRepository;
    private final Logger log = LoggerFactory.getLogger(AdminController.class);

    public AdminController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @GetMapping("/showLogin")
    public String showLogin(Model model) {
        return "showLogin"; // templates/showLogin.html
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes ra) {

        log.info("Login attempt for email='{}'", email);

        // defensive: check null/empty
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            ra.addFlashAttribute("error", "Please enter both email and password.");
            log.info("Login failed: missing email/password");
            return "redirect:/api/admin/showLogin";
        }

        Admin admin = adminRepository.findByEmail(email);
        if (admin == null) {
            ra.addFlashAttribute("error", "No admin account found with that email.");
            log.info("Login failed: admin not found for email={}", email);
            return "redirect:/api/admin/showLogin";
        }

        // NOTE: for dev we compare plain text; in prod use passwordEncoder.matches(...)
        if (!admin.getPassword().equals(password)) {
            ra.addFlashAttribute("error", "Invalid credentials.");
            log.info("Login failed: wrong password for email={}", email);
            return "redirect:/api/admin/showLogin";
        }

        // success
        session.setAttribute("adminEmail", admin.getEmail());
        session.setAttribute("isAdmin", true);
        log.info("Login successful for email={}", email);
        return "redirect:/api/admin/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        Object adminEmail = session.getAttribute("adminEmail");
        if (adminEmail == null) {
            return "redirect:/api/admin/showLogin";
        }
        model.addAttribute("message", "Welcome, " + adminEmail);
        return "adminDashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes ra) {
        session.invalidate();
        ra.addFlashAttribute("success", "Logged out successfully");
        return "redirect:/api/admin/showLogin";
    }
}
