package com.tnsif.adminservices.service;

import com.tnsif.adminservices.entity.Admin;
import com.tnsif.adminservices.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    
    @Autowired
    private AdminRepository adminRepository;
    
    // Create or save admin
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
    
    // Get all admins
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
    
    // Get admin by ID
    public Optional<Admin> getAdminById(Integer adminId) {
        return adminRepository.findById(adminId);
    }
    
    // Update admin
    public Admin updateAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
    
    // Delete admin
    public void deleteAdmin(Integer adminId) {
        adminRepository.deleteById(adminId);
    }
}