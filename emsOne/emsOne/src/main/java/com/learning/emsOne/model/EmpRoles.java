package com.learning.emsOne.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table (name = "roles")
@Data
public class EmpRoles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

//    @Column(name = "r_cre_time")
//    private LocalDateTime createdTime;
//
//    @Column(name = "r_created_by")
//    private String createdBy;
//
//    @Column(name = "r_mod_time")
//    private LocalDateTime modifiedTime;
//
//    @Column(name = "r_modified_by")
//    private String modifiedBy;

    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private List<Emp> emp;

//    public EmpRoles() {};
//
//    public EmpRoles(Long id, String name, LocalDateTime createdTime, String createdBy, LocalDateTime modifiedTime, String modifiedBy, Set<Emp> emp) {
//        this.id = id;
//        this.name = name;
//        this.createdTime = createdTime;
//        this.createdBy = createdBy;
//        this.modifiedTime = modifiedTime;
//        this.modifiedBy = modifiedBy;
//        this.emp = emp;
//    }
//
//    public EmpRoles(Long id, String name) {
//        this.id = id;
//        this.name = name;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public LocalDateTime getCreatedTime() {
//        return createdTime;
//    }
//
//    public void setCreatedTime(LocalDateTime createdTime) {
//        this.createdTime = createdTime;
//    }
//
//    public String getCreatedBy() {
//        return createdBy;
//    }
//
//    public void setCreatedBy(String createdBy) {
//        this.createdBy = createdBy;
//    }
//
//    public LocalDateTime getModifiedTime() {
//        return modifiedTime;
//    }
//
//    public void setModifiedTime(LocalDateTime modifiedTime) {
//        this.modifiedTime = modifiedTime;
//    }
//
//    public String getModifiedBy() {
//        return modifiedBy;
//    }
//
//    public void setModifiedBy(String modifiedBy) {
//        this.modifiedBy = modifiedBy;
//    }
//
//    public Set<Emp> getEmp() {
//        return emp;
//    }
//
//    public void setEmp(Set<Emp> emp) {
//        this.emp = emp;
//    }
}
