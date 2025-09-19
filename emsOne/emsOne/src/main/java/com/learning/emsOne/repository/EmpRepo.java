package com.learning.emsOne.repository;

import com.learning.emsOne.model.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpRepo extends JpaRepository<Emp, Long> {

    Optional<Emp> findByUserName(String userName);
    Optional<Emp> findByEmail(String email);
    Optional<Emp> findById(Long id);

    boolean existsByUserName(String userName);
    boolean existsByEmail(String email);
}
