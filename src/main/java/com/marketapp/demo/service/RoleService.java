package com.marketapp.demo.service;

import com.marketapp.demo.model.Role;
import com.marketapp.demo.repository.RoleRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> listarRoles() {
        return roleRepository.findAll();
    }
}
