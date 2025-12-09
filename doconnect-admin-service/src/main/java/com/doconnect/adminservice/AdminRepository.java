package com.doconnect.adminservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    // Spring Data JPA will implement this automatically by method name
    Admin findByEmail(String email);
}
