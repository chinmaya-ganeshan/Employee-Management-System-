package com.learning.emsOne.repository;

import com.learning.emsOne.model.EmpRoles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpRolesRepo extends JpaRepository<EmpRoles, Long> {
    Optional<EmpRoles> findByName(String name);
}
