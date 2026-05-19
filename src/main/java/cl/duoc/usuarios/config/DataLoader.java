package cl.duoc.usuarios.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import cl.duoc.usuarios.model.Contacto;
import cl.duoc.usuarios.model.Direccion;
import cl.duoc.usuarios.model.RolUsuario;
import cl.duoc.usuarios.model.Usuario;
import cl.duoc.usuarios.repository.ContactoRepository;
import cl.duoc.usuarios.repository.DireccionRepository;
import cl.duoc.usuarios.repository.UsuarioRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private DireccionRepository direccionRepository;

    @Autowired
    private ContactoRepository contactoRepository;

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() == 0) {

            // Usuario 1 - Cliente
            Usuario cliente = new Usuario();
            cliente.setRut("12345678-9");
            cliente.setNombre("Juan");
            cliente.setApellido("Pérez");
            cliente.setRol(RolUsuario.CLIENTE);
            usuarioRepository.save(cliente);

            Direccion dir1 = new Direccion();
            dir1.setCalle("Av. Providencia");
            dir1.setNumero("1234");
            dir1.setComuna("Providencia");
            dir1.setRegion("Metropolitana");
            dir1.setUsuario(cliente);
            direccionRepository.save(dir1);

            Contacto con1 = new Contacto();
            con1.setEmail("juan.perez@gmail.com");
            con1.setTelefono("+56912345678");
            con1.setUsuario(cliente);
            contactoRepository.save(con1);

            // Usuario 2 - Admin
            Usuario admin = new Usuario();
            admin.setRut("98765432-1");
            admin.setNombre("María");
            admin.setApellido("González");
            admin.setRol(RolUsuario.ADMIN);
            usuarioRepository.save(admin);

            Direccion dir2 = new Direccion();
            dir2.setCalle("Calle Las Condes");
            dir2.setNumero("567");
            dir2.setComuna("Las Condes");
            dir2.setRegion("Metropolitana");
            dir2.setUsuario(admin);
            direccionRepository.save(dir2);

            Contacto con2 = new Contacto();
            con2.setEmail("maria.gonzalez@gmail.com");
            con2.setTelefono("+56987654321");
            con2.setUsuario(admin);
            contactoRepository.save(con2);

            // Usuario 3 - Vendedor
            Usuario vendedor = new Usuario();
            vendedor.setRut("11111111-1");
            vendedor.setNombre("Carlos");
            vendedor.setApellido("López");
            vendedor.setRol(RolUsuario.VENDEDOR);
            usuarioRepository.save(vendedor);

            Direccion dir3 = new Direccion();
            dir3.setCalle("Av. Ñuñoa");
            dir3.setNumero("890");
            dir3.setComuna("Ñuñoa");
            dir3.setRegion("Metropolitana");
            dir3.setUsuario(vendedor);
            direccionRepository.save(dir3);

            Contacto con3 = new Contacto();
            con3.setEmail("carlos.lopez@gmail.com");
            con3.setTelefono("+56911111111");
            con3.setUsuario(vendedor);
            contactoRepository.save(con3);

            // Usuario 4 - Mecánico
            Usuario mecanico = new Usuario();
            mecanico.setRut("22222222-2");
            mecanico.setNombre("Ana");
            mecanico.setApellido("Martínez");
            mecanico.setRol(RolUsuario.MECANICO);
            usuarioRepository.save(mecanico);

            Direccion dir4 = new Direccion();
            dir4.setCalle("Calle Maipú");
            dir4.setNumero("321");
            dir4.setComuna("Maipú");
            dir4.setRegion("Metropolitana");
            dir4.setUsuario(mecanico);
            direccionRepository.save(dir4);

            Contacto con4 = new Contacto();
            con4.setEmail("ana.martinez@gmail.com");
            con4.setTelefono("+56922222222");
            con4.setUsuario(mecanico);
            contactoRepository.save(con4);

            System.out.println("Datos de usuarios cargados correctamente");
        } else {
            System.out.println("Ya existen datos en usuarios, no se cargaron datos iniciales");
        }
    }
}