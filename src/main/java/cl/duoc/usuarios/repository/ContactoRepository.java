package cl.duoc.usuarios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.usuarios.model.Contacto;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Integer> {

    //Buscar contacto por usuario
    Optional<Contacto> findByUsuarioId(Integer idUsuario);

    //Buscar por email
    Optional<Contacto> findByEmail(String email);

    //Verificar si existe un email
    boolean existsByEmail(String email);
}