package com.learning.emsOne.service;

import com.learning.emsOne.model.EmployeesProfiles;
import com.learning.emsOne.repository.EmployeesProfilesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmployeesProfilesService {

    @Autowired
    private EmployeesProfilesRepo profilesRepo;

    public EmployeesProfiles getProfiles(Long id){
        return profilesRepo.findById(id).orElse(null);
    }

    public List<EmployeesProfiles> getAllProfiles(){
        return profilesRepo.findAll();
    }

    public EmployeesProfiles addProfiles(EmployeesProfiles employeesProfiles){
        employeesProfiles.setCreatedTime(LocalDateTime.now());
        employeesProfiles.setCreatedBy(employeesProfiles.getFirstName());
        return profilesRepo.save(employeesProfiles);
    }

//    public EmployeesProfiles updateProfies(EmployeesProfiles employeesProfiles, Long id){
//        employeesProfiles.setId(id); //add setId setter in entity class
//        return profilesRepo.save(employeesProfiles);
//    }

    public EmployeesProfiles updateProfiles(EmployeesProfiles employeesProfiles, Long id) {
        EmployeesProfiles existingProfile = profilesRepo.findById(id).orElseThrow(() -> new RuntimeException("emp not found with id: " + id));


        existingProfile.setFirstName(employeesProfiles.getFirstName());
        existingProfile.setLastName(employeesProfiles.getLastName());
        existingProfile.setDepartment(employeesProfiles.getDepartment());
        existingProfile.setDesignation(employeesProfiles.getDesignation());
        existingProfile.setPhoneNumber(employeesProfiles.getPhoneNumber());
        existingProfile.setAddress(employeesProfiles.getAddress());
        existingProfile.setModifiedTime(LocalDateTime.now());
        existingProfile.setModifiedBy(existingProfile.getFirstName());

        return profilesRepo.save(existingProfile);


    }

    public String deleteProfiles(Long id){
        EmployeesProfiles existingProfile = profilesRepo.findById(id).orElseThrow(() -> new RuntimeException("emp with id " + id + " does not exist"));

        profilesRepo.deleteById(id);

        return "deleted " + existingProfile.getFirstName() +" successfully";
    }
}
