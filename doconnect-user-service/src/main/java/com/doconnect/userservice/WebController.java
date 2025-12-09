package com.doconnect.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/api/public")
public class WebController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private NotificationService notificationService;

    // Register Page
    @GetMapping("/showRegister")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/userFormRegister")
    public String registerUser(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            redirectAttributes.addFlashAttribute("error", "Email already registered!");
            return "redirect:/api/public/showRegister";
        }
        userRepository.save(user);
        redirectAttributes.addFlashAttribute("success", "User registered successfully!");
        return "redirect:/api/public/showRegister";
    }

    // Login Page
    @GetMapping("/showLogin")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/userLogin")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            RedirectAttributes redirectAttributes) {
        User existing = userRepository.findByEmail(email);
        if (existing != null && existing.getPassword().equals(password)) {
            redirectAttributes.addFlashAttribute("success", "Login successful!");
            return "redirect:/api/public/dashboard";
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid email or password!");
            return "redirect:/api/public/showLogin";
        }
    }

    @GetMapping("/dashboard")
    public String showDashboard() {
        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("success", "Logged out successfully!");
        return "redirect:/api/public/showLogin";
    }

 // Show Question Form — ensure a 'question' model attribute exists for Thymeleaf binding
    @GetMapping("/showPostQuestion")
    public String showQuestionForm(Model model) {
        model.addAttribute("question", new Question()); // important for th:object="${question}"
        return "postQuestion";
    }


    @PostMapping("/submitQuestion")
    public String submitQuestion(@ModelAttribute Question question, RedirectAttributes redirectAttributes) {
        // ensure correct defaults: not visible to users until admin approves
        question.setApproved(false);
        question.setActive(true);
        questionRepository.save(question);

        // notify admin (console)
        try {
            notificationService.sendNewQuestionEmail(question);
        } catch (Exception e) {
            System.out.println("Notification error: " + e.getMessage());
        }
        redirectAttributes.addFlashAttribute("success", "Question posted successfully! Waiting for admin approval.");
        return "redirect:/api/public/viewQuestions";
    }


    @GetMapping("/viewQuestions")
    public String viewActiveQuestions(Model model) {
        model.addAttribute("questions", questionRepository.findByActiveTrueAndApprovedTrue());
        return "viewQuestions";
    }


    @GetMapping("/searchQuestions")
    public String searchQuestions(@RequestParam("keyword") String keyword, Model model) {
        List<Question> results = questionRepository.findByTitleContainingIgnoreCase(keyword);
        if (results.isEmpty()) {
            results = questionRepository.findByDescriptionContainingIgnoreCase(keyword);
        }
        if (results.isEmpty()) {
            results = questionRepository.findByPostedByContainingIgnoreCase(keyword);
        }
        // filter only active and approved
        results.removeIf(q -> !(q.isActive() && q.isApproved()));
        model.addAttribute("questions", results);
        model.addAttribute("keyword", keyword);
        return "viewQuestions";
    }

    // Answers
    @GetMapping("/viewAnswers/{questionId}")
    public String viewAnswers(@PathVariable Long questionId, Model model) {
        Question question = questionRepository.findById(questionId).orElse(null);
        if (question == null) {
            return "redirect:/api/public/viewQuestions";
        }
        model.addAttribute("question", question);
        model.addAttribute("answers", answerRepository.findByQuestionIdAndApprovedTrue(questionId));
        model.addAttribute("answer", new Answer());
        return "answers";
    }

    @PostMapping("/submitAnswer/{questionId}")
    public String submitAnswer(@PathVariable Long questionId,
                               @ModelAttribute Answer answer,
                               RedirectAttributes redirectAttributes) {
        Question question = questionRepository.findById(questionId).orElse(null);
        if (question == null) {
            redirectAttributes.addFlashAttribute("error", "Question not found!");
            return "redirect:/api/public/viewQuestions";
        }
        answer.setQuestion(question);
        answer.setApproved(false);
        answerRepository.save(answer);
        try {
            notificationService.sendNewAnswerEmail(answer);
        } catch (Exception e) {
            System.out.println("Notification error: " + e.getMessage());
        }
        redirectAttributes.addFlashAttribute("success", "Answer posted successfully! Waiting for admin approval.");
        return "redirect:/api/public/viewAnswers/" + questionId;
    }
}
