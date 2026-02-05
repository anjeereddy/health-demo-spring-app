package com.example.demoapi.controller;

import com.example.demoapi.entity.Role;
import com.example.demoapi.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // Only ADMIN can create roles
    @PostMapping
    public Role createRole(@RequestParam String name, @RequestParam Long roleId, @RequestParam String accessType) {
        return roleService.createRole(name, roleId,accessType);
    }

    // Any authenticated user can view roles
    @GetMapping
    public List<Role> getRoles() {
        return roleService.getAllRoles();
    }



}
