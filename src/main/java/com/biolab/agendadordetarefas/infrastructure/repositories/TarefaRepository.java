package com.biolab.agendadordetarefas.infrastructure.repositories;

import com.biolab.agendadordetarefas.infrastructure.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


//Interface para usar o banco

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Método para procurar o usuario pelo Email
    Usuario findByEmail (String email);
}