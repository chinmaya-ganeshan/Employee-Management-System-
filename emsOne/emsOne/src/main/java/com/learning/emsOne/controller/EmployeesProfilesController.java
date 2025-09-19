//package com.learning.emsOne.controller;
//
//import com.learning.emsOne.model.Emp;
//import com.learning.emsOne.model.EmployeesProfiles;
//import com.learning.emsOne.model.UpdateDto;
//import com.learning.emsOne.repository.EmpRepo;
//import com.learning.emsOne.repository.EmpRolesRepo;
//import com.learning.emsOne.repository.EmployeesProfilesRepo;
//import com.learning.emsOne.service.EmpService;
//import com.learning.emsOne.service.EmployeesProfilesService;
//import com.learning.emsOne.util.JwtUtil;
//import jakarta.servlet.http.Cookie;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin("*")
//public class EmployeesProfilesController {
//
//    @Autowired
//    private EmpService empService;
//
//    @Autowired
//    private EmployeesProfilesService profilesService;
//
//    @Autowired
//    private EmployeesProfilesRepo employeesProfilesRepo;
//
//    @Autowired
//    private EmpRepo empRepo;
//
//    @Autowired
//    private EmpRolesRepo rolesRepo;
//
//    @Autowired
//    private AuthenticationManager authenticationManager;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder();
//    @PostMapping("/register/emp")
//    public Emp register(@RequestBody Emp emp){
//        emp.setCreatedTime(LocalDateTime.now());
//        emp.setModifiedTime(LocalDateTime.now());
//        emp.setCreatedBy("SYSTEM");
//        emp.setModifiedBy("SYSTEM");
//        emp.setPassword(bCryptPasswordEncoder.encode(emp.getPassword()));
//        return empRepo.save(emp);
//
//    }
//
////    @PostMapping("/")
//
//
//
//
//
//
//
////    @PostMapping("/register")
////    public EmployeesProfiles register(@RequestBody EmployeesProfiles employeesProfiles) {
////        // save profile
////        EmployeesProfiles savedProfile = profilesService.addProfiles(employeesProfiles);
////
//////        // attach role logic
//////        if (empRepo.count() == 0) {
//////            // first user gets ADMIN
//////            EmpRoles adminRole = rolesRepo.findByName("ADMIN")
//////                    .orElseGet(() -> rolesRepo.save(new EmpRoles("ADMIN")));
//////            savedProfile.getEmp().setRoles(Set.of(adminRole));
//////        } else {
//////            // others get USER
//////            EmpRoles userRole = rolesRepo.findByName("USER")
//////                    .orElseGet(() -> rolesRepo.save(new EmpRoles(null, "USER")));
//////            savedProfile.getEmp().setRoles(Set.of(userRole));
//////        }
////
////        empRepo.save(savedProfile.getEmp()); // update roles in Emp
////        return savedProfile;
////    }
//
////BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder();
////@PostMapping("/register")
////public EmployeesProfiles registerProfile(@RequestBody EmployeesProfiles employeesProfiles) {
////    // Encode the password before saving
////    employeesProfiles.getEmp().setPassword();
////
////    // Save profile
////    EmployeesProfiles savedProfile = profilesService.addProfiles(employeesProfiles);
////
////    // Ensure roles are saved with the user
////    empRepo.save(savedProfile.getEmp());
////
////    return savedProfile;
////}
//
//    @GetMapping("/register/ga")
//    public List<EmployeesProfiles> getAllProfiles() {
//        return profilesService.getAllProfiles();
//    }
//
//    @PutMapping("/register/update/{id}")
//    public EmployeesProfiles update(@RequestBody EmployeesProfiles employeesProfiles, @PathVariable Long id) {
//        return profilesService.updateProfiles(employeesProfiles, id);
//    }
//
//    @DeleteMapping("/register/delete/{id}")
//    public String delete(@PathVariable Long id) {
//        return profilesService.deleteProfiles(id);
//    }
//
//    /**
//     * Login and return JWT token.
//     */
//    @PostMapping("/login")
//    public Map login(@RequestBody Emp emp, HttpServletResponse response) {
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(emp.getUserName(), emp.getPassword())
//        );
//
//        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//       String Token= jwtUtil.generateToken(userDetails.getUsername());
//        Map<String,Object>mp=new HashMap<>();
//        mp.put("Token",Token);
//        Cookie cookie = new Cookie("authToken", Token);
//        cookie.setHttpOnly(true);
//        cookie.setSecure(false); // Set to true if using HTTPS
//        cookie.setPath("/");
//        cookie.setMaxAge(3600); // 1 hour
//        cookie.setDomain("localhost");
//        response.addHeader("Set-Cookie", String.format("authToken=%s; HttpOnly; Path=/; Max-Age=3600; SameSite=None", Token));
//        return mp;
//    }
//
//
//    @PostMapping("/addEmp")
//    public EmployeesProfiles addMethod(@RequestBody EmployeesProfiles employeesProfiles){
//        employeesProfiles.setCreatedTime(LocalDateTime.now());
//        employeesProfiles.setCreatedBy(employeesProfiles.getFirstName());
//        employeesProfiles.setModifiedTime(LocalDateTime.now());
//        employeesProfiles.setModifiedBy(employeesProfiles.getFirstName());
//        return employeesProfilesRepo.save(employeesProfiles);
//    }
//
//    @GetMapping("/showAll")
//    public List<EmployeesProfiles> getAllMethod(){
//        return employeesProfilesRepo.findAll();
//    }
//
////    @PutMapping("/updateEmp/{id}")
////    public ResponseEntity<EmployeesProfiles> updateMethod(@RequestBody UpdateDto updaterequest, @PathVariable Long id){
////       // employeesProfiles.setId(id);
////        Optional<EmployeesProfiles> emppp = employeesProfilesRepo.findById(id);
////        if(emppp != null) {
////            EmployeesProfiles emp = new EmployeesProfiles();
////            emp.setFirstName(updaterequest.getFirstName());
////            emp.setLastName(updaterequest.getFirstName());
////            emp.setEmail(updaterequest.getEmail());
////            EmployeesProfiles result =  employeesProfilesRepo.save(emp);
////            return ResponseEntity.ok(result);
////        }
////        else{
////            return null;
////        }
////    }
//
//    @PutMapping("/updateEmp/{id}")
//    public ResponseEntity<EmployeesProfiles> updateMethod(@RequestBody UpdateDto updateRequest, @PathVariable Long id) {
//        Optional<EmployeesProfiles> optionalEmp = employeesProfilesRepo.findById(id);
//
//        if (optionalEmp.isPresent()) {
//            EmployeesProfiles emp = optionalEmp.get(); // ✅ use existing record
//            emp.setFirstName(updateRequest.getFirstName());
//            emp.setLastName(updateRequest.getLastName());
//            emp.setEmail(updateRequest.getEmail());
//            emp.setModifiedTime(LocalDateTime.now());
//            emp.setModifiedBy("SYSTEM");
//
//            EmployeesProfiles result = employeesProfilesRepo.save(emp); // ✅ update
//            return ResponseEntity.ok(result);
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//
//    @DeleteMapping("/deleteEmp/{id}")
//    public String deleteMethod(@PathVariable Long id){
//        employeesProfilesRepo.deleteById(id);
//        return "deleted successfully";
//    }
//
//}




package com.learning.emsOne.controller;

import com.learning.emsOne.model.Emp;
import com.learning.emsOne.model.EmployeesProfiles;
import com.learning.emsOne.model.UpdateDto;
import com.learning.emsOne.repository.EmpRepo;
import com.learning.emsOne.repository.EmpRolesRepo;
import com.learning.emsOne.repository.EmployeesProfilesRepo;
import com.learning.emsOne.service.EmpService;
import com.learning.emsOne.service.EmployeesProfilesService;
import com.learning.emsOne.util.JwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class EmployeesProfilesController {

    @Autowired
    private EmpService empService;

    @Autowired
    private EmployeesProfilesService profilesService;

    @Autowired
    private EmployeesProfilesRepo employeesProfilesRepo;

    @Autowired
    private EmpRepo empRepo;

    @Autowired
    private EmpRolesRepo rolesRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/register/emp")
    public Emp register(@RequestBody Emp emp) {
        emp.setCreatedTime(LocalDateTime.now());
        emp.setModifiedTime(LocalDateTime.now());
        emp.setCreatedBy("SYSTEM");
        emp.setModifiedBy("SYSTEM");
        emp.setPassword(bCryptPasswordEncoder.encode(emp.getPassword()));
        return empRepo.save(emp);
    }

    @GetMapping("/register/ga")
    public List<EmployeesProfiles> getAllProfiles() {
        return profilesService.getAllProfiles();
    }

    @PutMapping("/register/update/{id}")
    public EmployeesProfiles update(@RequestBody EmployeesProfiles employeesProfiles, @PathVariable Long id) {
        return profilesService.updateProfiles(employeesProfiles, id);
    }

    @DeleteMapping("/register/delete/{id}")
    public String delete(@PathVariable Long id) {
        return profilesService.deleteProfiles(id);
    }

    // NEW ENDPOINT: Toggle employee status
    @PutMapping("/register/toggle-status/{id}")
    public ResponseEntity<String> toggleEmployeeStatus(@PathVariable Long id, @RequestBody Map<String, Boolean> statusRequest) {
        try {
            Optional<EmployeesProfiles> optionalProfile = employeesProfilesRepo.findById(id);
            if (optionalProfile.isPresent()) {
                EmployeesProfiles profile = optionalProfile.get();
                Emp emp = profile.getEmp();

                // Toggle the enabled status
                Boolean newStatus = statusRequest.get("enabled");
                if (newStatus != null) {
                    emp.setEnabled(newStatus);
                    emp.setModifiedTime(LocalDateTime.now());
                    emp.setModifiedBy("SYSTEM");

                    empRepo.save(emp);
                    return ResponseEntity.ok("Status updated successfully");
                } else {
                    return ResponseEntity.badRequest().body("Invalid status value");
                }
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating status: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public Map login(@RequestBody Emp emp, HttpServletResponse response) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(emp.getUserName(), emp.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String Token = jwtUtil.generateToken(userDetails.getUsername());
        Map<String, Object> mp = new HashMap<>();
        mp.put("Token", Token);
        Cookie cookie = new Cookie("authToken", Token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(3600);
        cookie.setDomain("localhost");
        response.addHeader("Set-Cookie", String.format("authToken=%s; HttpOnly; Path=/; Max-Age=3600; SameSite=None", Token));
        return mp;
    }

    @PostMapping("/addEmp")
    public EmployeesProfiles addMethod(@RequestBody EmployeesProfiles employeesProfiles) {
        employeesProfiles.setCreatedTime(LocalDateTime.now());
        employeesProfiles.setCreatedBy(employeesProfiles.getFirstName());
        employeesProfiles.setModifiedTime(LocalDateTime.now());
        employeesProfiles.setModifiedBy(employeesProfiles.getFirstName());
        return employeesProfilesRepo.save(employeesProfiles);
    }

    @GetMapping("/showAll")
    public List<EmployeesProfiles> getAllMethod() {
        return employeesProfilesRepo.findAll();
    }

    @PutMapping("/updateEmp/{id}")
    public ResponseEntity<EmployeesProfiles> updateMethod(@RequestBody UpdateDto updateRequest, @PathVariable Long id) {
        Optional<EmployeesProfiles> optionalEmp = employeesProfilesRepo.findById(id);

        if (optionalEmp.isPresent()) {
            EmployeesProfiles emp = optionalEmp.get();
            emp.setFirstName(updateRequest.getFirstName());
            emp.setLastName(updateRequest.getLastName());
            emp.setEmail(updateRequest.getEmail());
            emp.setModifiedTime(LocalDateTime.now());
            emp.setModifiedBy("SYSTEM");

            EmployeesProfiles result = employeesProfilesRepo.save(emp);
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deleteEmp/{id}")
    public String deleteMethod(@PathVariable Long id) {
        employeesProfilesRepo.deleteById(id);
        return "deleted successfully";
    }
}