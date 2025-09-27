package com.example.demosba301.service;

import com.example.demosba301.entity.Role;
import com.example.demosba301.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService{

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public Role findByRoleName(String roleName) {
        return roleRepository.findByRoleName(roleName);
    }

    @Override
    public Role addRole(Role role) {
        Role roleTemp = roleRepository.findById(role.getRoleId()).orElse(null);
        if(roleTemp == null){
            return roleRepository.save(role);
        }
        return null;
    }

    @Override
    public Role updateRole(Role role) {
        Role roleTemp = roleRepository.findById(role.getRoleId()).orElse(null);
        if(roleTemp != null) {
            roleTemp.setRoleName(role.getRoleName());
        }
            return roleRepository.save(roleTemp);
    }

    @Override
    public void deleteRole(int roleId) {
        roleRepository.deleteById(roleId);
    }

    @Override
    public Role getById(int roleId) {
        return roleRepository.findById(roleId).orElse(null) ;
    }

    @Override
    public List<Role> getRoles() {
        return List.of();
    }
}
