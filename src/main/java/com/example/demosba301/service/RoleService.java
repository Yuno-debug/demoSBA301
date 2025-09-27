package com.example.demosba301.service;

import com.example.demosba301.entity.Role;

import java.util.List;

public interface RoleService {
    public Role findByRoleName(String roleName);
    public Role addRole(Role role);
    public Role updateRole(Role role);
    public void deleteRole(int roleId);
    public Role getById(int roleId);
    public List<Role> getRoles();
}

