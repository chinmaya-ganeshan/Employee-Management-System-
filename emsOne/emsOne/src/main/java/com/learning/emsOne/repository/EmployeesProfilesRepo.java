package com.learning.emsOne.repository;

import com.learning.emsOne.model.EmployeesProfiles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeesProfilesRepo extends JpaRepository<EmployeesProfiles, Long> {

    boolean existsByEmail(String email);

    Optional<EmployeesProfiles> findByEmail(String email);

    List<EmployeesProfiles> findByDepartment(String department);

    List<EmployeesProfiles> findByFirstName(String firstName);

    List<EmployeesProfiles> findByLastName(String lastName);
}
