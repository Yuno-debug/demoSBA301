package com.example.demosba301.controller;

import com.example.demosba301.entity.Role;
import com.example.demosba301.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role")
@CrossOrigin
@Tag(name = "Role API", description = "API for role management")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Operation(summary = "Get all roles",description = "Retrieves a list of all roles")
    @GetMapping("/")
    public ResponseEntity<List<Role>> getRoles(){
        return ResponseEntity.ok(roleService.getRoles());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Role> getRoleById(int roleId){
        return ResponseEntity.ok(roleService.getById(roleId));
    }

    @PostMapping("/")
    public ResponseEntity<Role> addRole(@RequestBody Role role){
        return ResponseEntity.ok(roleService.addRole(role));
    }

    @PutMapping("/")
    public ResponseEntity<Role> updateRole(@RequestBody Role role){
        return ResponseEntity.ok(roleService.updateRole(role));
    }

    @DeleteMapping("/{roleId}")
    public void deleteRole(@PathVariable int roleId){
        roleService.deleteRole(roleId);
    }

}
