package com.example.nextedubd.repositories.users;

import com.example.nextedubd.entities.users.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmailUsuarioIgnoreCase(String emailUsuario);

    boolean existsByEmailUsuarioIgnoreCaseAndIdUsuarioNot(String emailUsuario, Long idUsuario);
}
