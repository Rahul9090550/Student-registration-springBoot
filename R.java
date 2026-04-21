package com.student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface R extends JpaRepository<S, Integer> {
    // jpa gives all basic crud for free
}
