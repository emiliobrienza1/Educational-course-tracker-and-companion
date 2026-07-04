package com.example.ibm_companion.repository;


import com.example.ibm_companion.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    //fid user by their email
    User findByEmail(String email);
    //find user by their username
    User findByUsername(String username);

}