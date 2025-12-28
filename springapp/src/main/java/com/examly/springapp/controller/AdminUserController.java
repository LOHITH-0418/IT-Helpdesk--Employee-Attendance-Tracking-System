package com.examly.springapp.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@RestController
@RequestMapping("/admin")
public class AdminUserController {
    
    @Autowired
    private AdminUserRepository adminUserRepository;
    
    @PostMapping("/create")
    public AdminUser createAdmin(@RequestBody AdminUser adminUser) {
        return adminUserRepository.save(adminUser);
    }
    
    @GetMapping("/{id}")
    public AdminUser getAdminById(@PathVariable Long id){
        return adminUserRepository.findById(id).orElse(null);
    }
    
    @PutMapping("/{id}")
    public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser adminUser) {
        if (adminUserRepository.existsById(id)) {
            adminUser.setAdminUserId(id);
            return adminUserRepository.save(adminUser);
        }
        return null;
    }
    
    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return adminUserRepository.findAll();
    }
}