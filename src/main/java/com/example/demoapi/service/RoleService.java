package com.example.demoapi.service;

import com.example.demoapi.entity.Role;
import com.example.demoapi.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role createRole(String roleName, Long roleId,String roleAccessType) {
        return roleRepository.findByRoleName(roleName)
                .orElseGet(() -> roleRepository.save(new Role(roleName,roleId, roleAccessType)));
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
