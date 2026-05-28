package com.example.biolab.repositories;

import com.example.biolab.entities.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<user,Long> {
}
