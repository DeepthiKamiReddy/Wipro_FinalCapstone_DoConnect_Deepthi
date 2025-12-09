package com.doconnect.adminservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByActiveTrue();          // active questions
    List<Question> findByApprovedTrue();        // approved questions
    List<Question> findByActiveTrueAndApprovedTrue(); // active + approved
}
