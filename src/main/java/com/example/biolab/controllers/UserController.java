package com.example.biolab.controllers;

import com.example.biolab.entities.user;
import com.example.biolab.repositories.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("usuario")
public class UserController {
    private final UsuarioRepository usuarioRepository;

    public UserController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping
    public user criarUsuario(@RequestBody user u){
        user user = new user(u.getNome(), u.getEmail());
        usuarioRepository.save(user);;
        return user;
    }
    @GetMapping
    public List<user> mostrarUsers(){
        List<user> ListarUsers = usuarioRepository.findAll();
        return ListarUsers;
    }

}
