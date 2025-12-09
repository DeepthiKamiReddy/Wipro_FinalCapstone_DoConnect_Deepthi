package com.doconnect.adminservice;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/api/admin/answers")
public class AdminAnswerController {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;

    public AdminAnswerController(AnswerRepository answerRepository, QuestionRepository questionRepository) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
    }

    @GetMapping
    public String listAnswers(Model model) {
        List<Answer> all = answerRepository.findAll();
        model.addAttribute("answers", all);
        return "adminAnswers";
    }

    @GetMapping("/approve/{id}")
    public String approveAnswer(@PathVariable Long id, HttpSession session, RedirectAttributes ra) {
        answerRepository.findById(id).ifPresent(a -> {
            a.setApproved(true);
            answerRepository.save(a);
        });
        ra.addFlashAttribute("success", "Answer approved");
        return "redirect:/api/admin/answers";
    }

    @GetMapping("/delete/{id}")
    public String deleteAnswer(@PathVariable Long id, RedirectAttributes ra) {
        answerRepository.deleteById(id);
        ra.addFlashAttribute("success", "Answer deleted");
        return "redirect:/api/admin/answers";
    }

    @GetMapping("/byQuestion/{questionId}")
    public String answersByQuestion(@PathVariable Long questionId, Model model) {
        List<Answer> answers = answerRepository.findByQuestionId(questionId);
        model.addAttribute("answers", answers);
        return "adminAnswers";
    }
}
