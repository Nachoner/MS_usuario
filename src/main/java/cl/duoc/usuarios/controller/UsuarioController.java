package cl.duoc.usuarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.usuarios.dto.UsuarioDTO;
import cl.duoc.usuarios.model.Contacto;
import cl.duoc.usuarios.model.Direccion;
import cl.duoc.usuarios.model.RolUsuario;
import cl.duoc.usuarios.model.Usuario;
import cl.duoc.usuarios.service.UsuarioService;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    //Todos los usuarios
    @GetMapping
   public ResponseEntity<List<UsuarioDTO>> obtenerTodos() {
    List<UsuarioDTO> dtos = usuarioService.obtenerTodos()
            .stream()
            .map(usuarioService::convertirADTO)
            .toList();
    return ResponseEntity.ok(dtos);
   }

    //Usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> obtenerPorId(@PathVariable Integer id) {
        return usuarioService.obtenerPorId(id)
            .map(usuarioService::convertirADTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    //Usuario por RUT
   @GetMapping("/rut/{rut}")
    public ResponseEntity<UsuarioDTO> obtenerPorRut(@PathVariable String rut) {
         return usuarioService.obtenerPorRut(rut)
            .map(usuarioService::convertirADTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    //Usuarios por rol
    @GetMapping("/rol/{rol}")
    public ResponseEntity<List<UsuarioDTO>> obtenerPorRol(@PathVariable RolUsuario rol) {
        List<UsuarioDTO> dtos = usuarioService.obtenerPorRol(rol)
            .stream()
            .map(usuarioService::convertirADTO)
            .toList();
        return ResponseEntity.ok(dtos);
    }

    //Solo activos
    @GetMapping("/activos")
    public ResponseEntity<List<UsuarioDTO>> obtenerActivos() {
         List<UsuarioDTO> dtos = usuarioService.obtenerActivos()
            .stream()
            .map(usuarioService::convertirADTO)
            .toList();
         return ResponseEntity.ok(dtos);
    }

    //Crear usuario
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Usuario usuario) {
        try {
            Usuario nuevo = usuarioService.crear(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        try {
            Usuario actualizado = usuarioService.actualizar(id, usuario);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Desactivar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<?> desactivar(@PathVariable Integer id) {
        try {
            usuarioService.desactivar(id);
            return ResponseEntity.ok("Usuario desactivado correctamente");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //Actualizar dirección
    @PutMapping("/{id}/direccion")
    public ResponseEntity<?> actualizarDireccion(@PathVariable Integer id, @RequestBody Direccion direccion) {
        try {
            Direccion actualizada = usuarioService.actualizarDireccion(id, direccion);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Actualizar contacto
    @PutMapping("/{id}/contacto")
    public ResponseEntity<?> actualizarContacto(@PathVariable Integer id, @RequestBody Contacto contacto) {
        try {
            Contacto actualizado = usuarioService.actualizarContacto(id, contacto);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleEnumError(HttpMessageNotReadableException e) {
        return ResponseEntity.badRequest().body(
            "Rol inválido. Los valores permitidos son: CLIENTE, ADMIN, VENDEDOR, MECANICO"
        );
    }
}