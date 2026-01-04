package com.aiwritingcoach.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.aiwritingcoach.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
