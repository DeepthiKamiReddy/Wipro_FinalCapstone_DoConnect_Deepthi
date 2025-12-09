package com.doconnect.userservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // Filter by ACTIVE and APPROVED for normal user view
    List<Question> findByActiveTrue();
    List<Question> findByApprovedTrue();
    List<Question> findByActiveTrueAndApprovedTrue();

    // ===================== SEARCH METHODS =====================
    List<Question> findByTitleContainingIgnoreCase(String keyword);
    List<Question> findByDescriptionContainingIgnoreCase(String keyword);
    List<Question> findByPostedByContainingIgnoreCase(String keyword);
}
