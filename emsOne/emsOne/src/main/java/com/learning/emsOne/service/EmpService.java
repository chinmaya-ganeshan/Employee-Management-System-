package com.learning.emsOne.service;



import com.learning.emsOne.model.EmpRoles;
import com.learning.emsOne.model.Emp;
import com.learning.emsOne.repository.EmpRolesRepo;
import com.learning.emsOne.repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;

@Service
public class EmpService{

    @Autowired
    private EmpRepo userRepo;

    @Autowired
    private EmpRolesRepo roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Emp registerFirstUser(Emp user) {
        if (userRepo.count() > 0) {
            throw new RuntimeException("First user already exists, login instead.");
        }

        EmpRoles adminRole = roleRepo.findByName("ADMIN")
                .orElseGet(() -> {
                    EmpRoles role = new EmpRoles();
                    role.setName("ADMIN");
//                    role.setCreatedBy("system");
//                    role.setCreatedTime(LocalDateTime.now());
                    return roleRepo.save(role);
                });

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Collections.singleton(adminRole));
        user.setCreatedBy(user.getUserName());
        user.setCreatedTime(LocalDateTime.now());

        return userRepo.save(user);
    }

    public Emp registerUser(Emp user, String roleName) {
        EmpRoles role = roleRepo.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Collections.singleton(role));
        user.setCreatedBy("admin");
        user.setCreatedTime(LocalDateTime.now());

        return userRepo.save(user);
    }
}
