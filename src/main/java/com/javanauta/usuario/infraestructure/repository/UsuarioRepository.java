package com.javanauta.usuario.infraestructure.repository;


import com.javanauta.usuario.infraestructure.entity.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email); //serve para evitar o retorno de informações nulas, trata de uma forma melhor esse erro

    Optional<Usuario> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
