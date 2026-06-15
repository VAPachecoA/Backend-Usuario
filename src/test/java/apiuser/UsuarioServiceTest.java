package apiuser;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import apiuser.dto.LoginDTO;
import apiuser.model.Usuario;
import apiuser.repository.UsuarioRepository;
import apiuser.service.UsuarioService;

public class UsuarioServiceTest {
    @Mock
    private UsuarioRepository repositorio;

    @InjectMocks
    private UsuarioService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void guardarUsuario_porcorreo_mensajedeexito() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Juan");
        usuario.setApellido("Perez");
        usuario.setCorreo("juan@test.com");
        usuario.setPassword("Password1");
        usuario.setRut("12345678-9");
        usuario.setTelefono("+56912345678");

        when(repositorio.findByCorreo("juan@test.com")).thenReturn(Optional.empty());

        when(repositorio.save(any())).thenReturn(usuario);

        String resultado = service.GuardarUsuarios(usuario);

        assertTrue(resultado.contains("se guardo el usuario"));
    }

    @Test
    void guardarusuarioqueyaexiste() {
        Usuario usuarioExistente = new Usuario();
        usuarioExistente.setCorreo("juan@test.com");
        usuarioExistente.setPassword("Password1");

        when(repositorio.findByCorreo("juan@test.com")).thenReturn(Optional.of(usuarioExistente));

        String resultado = service.GuardarUsuarios(usuarioExistente);

        assertTrue(resultado.contains("ya existe el usuario"));

        verify(repositorio, never()).save(any());
    }

    @Test
    void iniciarSesion_correoNoExiste_debeRetornarCredencialesIncorrectas() {
        LoginDTO dto = new LoginDTO();
        dto.setCorreo("noexiste@test.com");
        dto.setPassword("cualquierCosa123");

        when(repositorio.findByCorreo("noexiste@test.com"))
                .thenReturn(Optional.empty());

        String resultado = service.IniciarSesion(dto);

        assertEquals("Credenciales Incorrectas", resultado);
    }

    @Test
    void borrarUsuario_idExistente_debeRetornarMensajeExito() {
        // ARRANGE
        // Creamos un usuario de prueba que "está en la base de datos"
        Usuario usuario = new Usuario();
        usuario.setNombre("Juan");
        usuario.setCorreo("juan@test.com");

        // Le decimos al repositorio simulado:
        // "cuando busquen el id 1L, di que SÍ existe ese usuario"
        when(repositorio.findById(1L))
                .thenReturn(Optional.of(usuario));

        // "cuando pidan borrar el id 1L, no hagas nada (simula el delete)"
        doNothing().when(repositorio).deleteById(1L);

        // ACT
        String resultado = service.borrarUsuario(1L);

        // ASSERT
        // Verificar que el mensaje dice que se eliminó
        assertTrue(resultado.contains("usuario eliminado"),
                "Deberia confirmar que el usuario fue eliminado");

        // Verificar que deleteById SÍ fue llamado con el id correcto
        verify(repositorio).deleteById(1L);
    }
}
