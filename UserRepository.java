package com.project.fitness.Repository;

import com.project.fitness.model.USER;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<USER, String> {

    USER findByEmail(String email);

    boolean existsByEmail(String email);
}