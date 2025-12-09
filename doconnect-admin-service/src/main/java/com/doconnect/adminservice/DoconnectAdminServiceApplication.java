package com.doconnect.adminservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DoconnectAdminServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DoconnectAdminServiceApplication.class, args);
    }

    // DEV helper: seed an admin account if none exists (you may already have this)
    @Bean
    public CommandLineRunner seedAdmin(AdminRepository adminRepository) {
        return args -> {
            try {
                long count = adminRepository.count();
                if (count == 0) {
                    Admin a = new Admin();
                    a.setName("Main Admin");
                    a.setEmail("admin@example.com");
                    a.setPassword("admin"); // dev-only plain text
                    a.setActive(true);
                    adminRepository.save(a);
                    System.out.println("Seeded admin: admin@example.com / admin");
                } else {
                    System.out.println("Admin already exists (count=" + count + ")");
                }
            } catch (Exception e) {
                System.err.println("Seed admin failed: " + e.getMessage());
            }
        };
    }

    // DEV helper: seed a sample question if none exists
    @Bean
    public CommandLineRunner seedQuestionIfEmpty(QuestionRepository questionRepository) {
        return args -> {
            try {
                long qcount = questionRepository.count();
                if (qcount == 0) {
                    Question q = new Question();
                    q.setTitle("Sample question for testing");
                    q.setDescription("This is a seeded sample question. Delete or edit later.");
                    q.setPostedBy("Test User");
                    q.setActive(true);
                    q.setApproved(false);
                    questionRepository.save(q);
                    System.out.println("Seeded sample question.");
                } else {
                    System.out.println("Questions already exist (count=" + qcount + ")");
                }
            } catch (Exception e) {
                System.err.println("Seed question failed: " + e.getMessage());
            }
        };
    }
}
