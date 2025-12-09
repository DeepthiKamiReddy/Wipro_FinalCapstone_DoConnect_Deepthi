package com.doconnect.adminservice;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "answers") // must match user-service table name
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String answerText;

    private String answeredBy;

    private boolean approved = false;

    private int likes = 0;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Answer() {}

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAnswerText() { return answerText; }
    public void setAnswerText(String answerText) { this.answerText = answerText; }

    public String getAnsweredBy() { return answeredBy; }
    public void setAnsweredBy(String answeredBy) { this.answeredBy = answeredBy; }

    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }

    public int getLikes() { return likes; }
    public void setLikes(int likes) { this.likes = likes; }

    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
