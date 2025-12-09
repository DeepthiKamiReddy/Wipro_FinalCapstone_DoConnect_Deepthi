package com.doconnect.userservice;

import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Async;

@Service
public class NotificationService {

    // Simple console-based notification so you do NOT need JavaMailSender or mail config.
    // This avoids missing-dependency errors in the IDE while still providing visible output.
    @Async
    public void sendNewQuestionEmail(Question q) {
        System.out.println("NOTIFICATION (new question) - Title: " + q.getTitle()
                + " PostedBy: " + q.getPostedBy());
    }

    @Async
    public void sendNewAnswerEmail(Answer a) {
        String qid = a.getQuestion() != null ? String.valueOf(a.getQuestion().getId()) : "unknown";
        System.out.println("NOTIFICATION (new answer) - Question ID: " + qid
                + " AnsweredBy: " + a.getAnsweredBy()
                + " Text: " + (a.getAnswerText() != null ? a.getAnswerText().substring(0, Math.min(80, a.getAnswerText().length())) : ""));
    }
}
