package cl.duoc.usuarios.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.usuarios.model.RolUsuario;
import cl.duoc.usuarios.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    //Buscar por rut
    Optional<Usuario> findByRut(String rut);

    //Buscar por rol
    List<Usuario> findByRol(RolUsuario rol);

    //Buscar solo activos
    List<Usuario> findByActivoTrue();

    //Buscar por rol y activo
    List<Usuario> findByRolAndActivoTrue(RolUsuario rol);

    //Verificar si existe un rut
    boolean existsByRut(String rut);
}