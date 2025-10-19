package com.marketapp.demo.service;

import com.marketapp.demo.model.User;
import com.marketapp.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> listarUsuarios() {
        return userRepository.findAll();
    }

    public void guardarUsuario(User usuario) {
        userRepository.save(usuario);
    }

    public void eliminarUsuario(Long id) {
        userRepository.deleteById(id);
    }

    public User obtenerUsuarioPorId(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // 🔹 Login (autenticación)
    public User login(String correo, String password) {
        Optional<User> opt = userRepository.findByCorreoAndPassword(correo, password);
        return opt.orElse(null);
    }
}
