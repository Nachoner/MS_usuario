package cl.duoc.usuarios.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.usuarios.dto.UsuarioDTO;
import cl.duoc.usuarios.model.Contacto;
import cl.duoc.usuarios.model.Direccion;
import cl.duoc.usuarios.model.RolUsuario;
import cl.duoc.usuarios.model.Usuario;
import cl.duoc.usuarios.repository.ContactoRepository;
import cl.duoc.usuarios.repository.DireccionRepository;
import cl.duoc.usuarios.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private DireccionRepository direccionRepository;

    @Autowired
    private ContactoRepository contactoRepository;

    //Obtener todos
    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    //Obtener por ID
    public Optional<Usuario> obtenerPorId(Integer id) {
        return usuarioRepository.findById(id);
    }

    //Obtener por rut
    public Optional<Usuario> obtenerPorRut(String rut) {
        return usuarioRepository.findByRut(rut);
    }

    //Obtener por rol
    public List<Usuario> obtenerPorRol(RolUsuario rol) {
        return usuarioRepository.findByRol(rol);
    }

    //Obtener activos
    public List<Usuario> obtenerActivos() {
        return usuarioRepository.findByActivoTrue();
    }

    //Crear usuario
    public Usuario crear(Usuario usuario) {
        if (usuarioRepository.existsByRut(usuario.getRut())) {
            throw new RuntimeException("Ya existe un usuario con el RUT: " + usuario.getRut());
        }

        if (usuario.getContacto() != null && contactoRepository.existsByEmail(usuario.getContacto().getEmail())) {
            throw new RuntimeException("Ya existe un usuario con el email: " + usuario.getContacto().getEmail());
        }

        if (usuario.getDireccion() != null) {
            usuario.getDireccion().setUsuario(usuario);
        }

        if (usuario.getContacto() != null) {
            usuario.getContacto().setUsuario(usuario);
        }

        return usuarioRepository.save(usuario);
    }

    //Actualizar usuario
    public Usuario actualizar(Integer id, Usuario usuarioNuevo) {
        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        usuarioExistente.setNombre(usuarioNuevo.getNombre());
        usuarioExistente.setApellido(usuarioNuevo.getApellido());
        usuarioExistente.setRol(usuarioNuevo.getRol());

        return usuarioRepository.save(usuarioExistente);
    }

    //Desactivar usuario
    public void desactivar(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    //Actualizar direccion
    public Direccion actualizarDireccion(Integer idUsuario, Direccion direccionNueva) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + idUsuario));

        Direccion direccion = direccionRepository.findByUsuarioId(idUsuario)
                .orElse(new Direccion());

        direccion.setCalle(direccionNueva.getCalle());
        direccion.setNumero(direccionNueva.getNumero());
        direccion.setComuna(direccionNueva.getComuna());
        direccion.setRegion(direccionNueva.getRegion());
        direccion.setUsuario(usuario);

        return direccionRepository.save(direccion);
    }

    //Actualizar contacto
    public Contacto actualizarContacto(Integer idUsuario, Contacto contactoNuevo) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + idUsuario));

        Contacto contacto = contactoRepository.findByUsuarioId(idUsuario)
                .orElse(new Contacto());

        contacto.setEmail(contactoNuevo.getEmail());
        contacto.setTelefono(contactoNuevo.getTelefono());
        contacto.setUsuario(usuario);

        return contactoRepository.save(contacto);
    }

    //DTO
    public UsuarioDTO convertirADTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setApellido(usuario.getApellido());
        dto.setRol(usuario.getRol());
    
        if (usuario.getDireccion() != null) {
            Map<String, Object> direccion = new HashMap<>();
            direccion.put("calle", usuario.getDireccion().getCalle());
            direccion.put("numero", usuario.getDireccion().getNumero());
            direccion.put("comuna", usuario.getDireccion().getComuna());
            direccion.put("region", usuario.getDireccion().getRegion());
            dto.setDireccion(direccion);
        }
    
        return dto;
    }
    
}