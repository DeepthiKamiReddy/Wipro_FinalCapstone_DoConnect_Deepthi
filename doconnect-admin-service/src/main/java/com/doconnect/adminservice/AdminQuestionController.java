package com.doconnect.adminservice;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/api/admin/questions")
public class AdminQuestionController {

    private final QuestionRepository questionRepository;

    public AdminQuestionController(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // List all questions (admin view)
    @GetMapping
    public String listQuestions(Model model) {
        model.addAttribute("questions", questionRepository.findAll());
        return "adminQuestions"; // templates/adminQuestions.html
    }

    // Approve question
    @GetMapping("/approve/{id}")
    public String approveQuestion(@PathVariable Long id, HttpSession session, RedirectAttributes ra) {
        String adminEmail = (String) session.getAttribute("adminEmail");
        questionRepository.findById(id).ifPresent(q -> {
            q.setApproved(true);
            q.setApprovedBy(adminEmail != null ? adminEmail : "admin");
            q.setApprovedAt(LocalDateTime.now());
            questionRepository.save(q);
        });
        ra.addFlashAttribute("success", "Question approved");
        return "redirect:/api/admin/questions";
    }

    // Deactivate (or delete) question
    @GetMapping("/deactivate/{id}")
    public String deactivateQuestion(@PathVariable Long id, RedirectAttributes ra) {
        questionRepository.findById(id).ifPresent(q -> {
            q.setActive(false);
            questionRepository.save(q);
        });
        ra.addFlashAttribute("success", "Question deactivated");
        return "redirect:/api/admin/questions";
    }

    // Delete permanently
    @GetMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id, RedirectAttributes ra) {
        questionRepository.deleteById(id);
        ra.addFlashAttribute("success", "Question deleted");
        return "redirect:/api/admin/questions";
    }

    // Close / mark resolved
    @GetMapping("/close/{id}")
    public String closeQuestion(@PathVariable Long id, RedirectAttributes ra) {
        questionRepository.findById(id).ifPresent(q -> {
            q.setCompleted(true);
            questionRepository.save(q);
        });
        ra.addFlashAttribute("success", "Question marked resolved");
        return "redirect:/api/admin/questions";
    }
}
