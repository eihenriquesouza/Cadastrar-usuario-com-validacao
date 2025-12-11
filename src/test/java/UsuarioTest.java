import org.example.Usuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {

    @Test
    public void testCadastrarUsuarioValido() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("Mario Junior", 66, "teste@teste.com");
        Assertions.assertTrue(resultado);
        Assertions.assertEquals("Mario Junior", usuario.getNome());
        Assertions.assertEquals(66, usuario.getIdade());
        Assertions.assertEquals("teste@teste.com", usuario.getEmail());
    }

    @Test
    public void testCadastrarUsuarioNomeInvalido() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("", 66, "teste@teste.com");
        Assertions.assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuarioNomeNulo() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.cadastrar(null, 66, "teste@teste.com"));
    }

    @Test
    public void testCadastrarUsuarioIdadeInvalida() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("Mario", 30, "teste@teste.com");
        Assertions.assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuarioIdadeIgual18() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("Mario", 45, "teste@teste.com");
        Assertions.assertTrue(resultado);
    }

    @Test
    public void testCadastrarUsuarioEmailInvalido() {
        Usuario usuario = new Usuario();
        boolean resultado = usuario.cadastrar("Mario", 66, "emailinvalido");
        Assertions.assertFalse(resultado);
    }

    @Test
    public void validarEmailValido() {
        Usuario usuario = new Usuario();
        Assertions.assertTrue(usuario.validarEmail("teste@teste.com.br"));
    }

    @Test
    public void validarEmailInvalido() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.validarEmail(null));
        Assertions.assertFalse(usuario.validarEmail("emailinvalido"));
        Assertions.assertFalse(usuario.validarEmail("@com"));
        Assertions.assertFalse(usuario.validarEmail(".com"));
    }

    @Test
    public void validarEmailSemPontoDepois() {
        Usuario usuario = new Usuario();
        Assertions.assertFalse(usuario.validarEmail("teste@dominio"));
    }
}
