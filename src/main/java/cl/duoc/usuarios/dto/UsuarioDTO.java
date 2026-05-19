package cl.duoc.usuarios.dto;

import java.util.Map;

import cl.duoc.usuarios.model.RolUsuario;
import lombok.Data;

@Data
public class UsuarioDTO {

    private Integer id;
    private String nombre;
    private String apellido;
    private RolUsuario rol;
    private Map<String, Object> direccion;
}