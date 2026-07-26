package com.ftr.ftr_user.repository;

import com.ftr.ftr_user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User, Long>{

    Optional<User> findByEmailId(String emailId);
}
