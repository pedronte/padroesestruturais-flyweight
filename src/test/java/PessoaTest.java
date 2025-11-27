import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class PessoaTest {

    @Test
    void deveRetornarCodigosPais() {
        CodigoPais brasil = CodigoPaisFactory.getCodigoPais("55", "Brasil");
        CodigoPais eua = CodigoPaisFactory.getCodigoPais("1", "Estados Unidos");
        CodigoPais canada = CodigoPaisFactory.getCodigoPais("1", "Estados Unidos");

        assertEquals("55", brasil.getCodigo());
        assertEquals("Brasil", brasil.getNome());

        assertEquals("1", eua.getCodigo());
        assertEquals("Estados Unidos", eua.getNome());

        // Deve retornar o mesmo objeto (Flyweight)
        assertSame(eua, canada);
    }

    @Test
    void deveRetornarTotalCodigosPais() {
        CodigoPaisFactory.getCodigoPais("55", "Brasil");
        CodigoPaisFactory.getCodigoPais("1", "Estados Unidos");
        CodigoPaisFactory.getCodigoPais("81", "Japão");
        CodigoPaisFactory.getCodigoPais("55", "Brasil"); // já existe, não aumenta a contagem

        assertEquals(3, CodigoPaisFactory.getTotalCodigosPais());
    }
}
