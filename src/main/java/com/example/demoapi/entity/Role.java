package com.example.demoapi.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;

    @Column(nullable = false, unique = true, updatable = false)
    private UUID roleUuid;

    @Column(nullable = false)
    private String roleName;

    private String roleAccessType;

    // Constructors
    public Role() {
        this.roleUuid = UUID.randomUUID(); // auto-generate UUID
    }

    public Role(String roleName,Long roleId, String roleAccessType) {
        this.roleUuid = UUID.randomUUID();
        this.roleName = roleName;
        this.roleId = roleId;
        this.roleAccessType = roleAccessType;
    }

    // Getters and Setters
    public Long getRoleId() {
        return roleId;
    }

    public UUID getRoleUuid() {
        return roleUuid;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleAccessType() {
        return roleAccessType;
    }

    public void setRoleAccessType(String roleAccessType) {
        this.roleAccessType = roleAccessType;
    }
}
