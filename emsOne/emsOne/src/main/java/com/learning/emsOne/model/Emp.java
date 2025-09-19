package com.learning.emsOne.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.internal.Cascade;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")

public class Emp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userName;

    @Column(nullable = false)
    private String password;

    @Column(unique = false, nullable = false)
    private String email;

    private boolean enabled = true;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<EmpRoles> roles = new HashSet<>();

    @Column(name = "r_cre_time")
    private LocalDateTime createdTime;

    @Column(name = "r_created_by")
    private String createdBy;

    @Column(name = "r_mod_time")
    private LocalDateTime modifiedTime;

    @Column(name = "r_modified_by")
    private String modifiedBy;

    @OneToOne(mappedBy = "emp")
    @JsonIgnore
    private EmployeesProfiles employeesProfiles;

    public Emp() {};

    public Emp(Long id, String userName, String password, String email, boolean enabled, Set<EmpRoles> roles, LocalDateTime createdTime, String createdBy, LocalDateTime modifiedTime, String modifiedBy, EmployeesProfiles employeesProfiles) {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.enabled = enabled;
        this.roles = roles;
        this.createdTime = createdTime;
        this.createdBy = createdBy;
        this.modifiedTime = modifiedTime;
        this.modifiedBy = modifiedBy;
        this.employeesProfiles = employeesProfiles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Set<EmpRoles> getRoles() {
        return roles;
    }

    public void setRoles(Set<EmpRoles> roles) {
        this.roles = roles;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(LocalDateTime createdTime) {
        this.createdTime = createdTime;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getModifiedTime() {
        return modifiedTime;
    }

    public void setModifiedTime(LocalDateTime modifiedTime) {
        this.modifiedTime = modifiedTime;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public EmployeesProfiles getEmployeesProfiles() {
        return employeesProfiles;
    }

    public void setEmployeesProfiles(EmployeesProfiles employeesProfiles) {
        this.employeesProfiles = employeesProfiles;
    }
}
