package com.doconnect.userservice;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {

    // Redirect root URL to the user login page
    @GetMapping({"/", "/home"})
    public String rootRedirect() {
        return "redirect:/api/public/showLogin";
    }

    // Optional: helpful shortcut if someone hits /public or /api/public
    @GetMapping("/api/public")
    public String apiPublicRoot() {
        return "redirect:/api/public/showLogin";
    }
}
