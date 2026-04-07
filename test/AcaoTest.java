import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AcaoTest {

    @Test
    public void deveExecutarAcaoAtacar() {
        IAcao acao = AcaoFactory.obterAcao("Atacar");
        assertEquals("Ataque realizado", acao.executar());
    }

    @Test
    public void deveExecutarAcaoDefender() {
        IAcao acao = AcaoFactory.obterAcao("Defender");
        assertEquals("Defesa ativada", acao.executar());
    }

    @Test
    public void deveExecutarAcaoCorrer() {
        IAcao acao = AcaoFactory.obterAcao("Correr");
        assertEquals("Corrida iniciada", acao.executar());
    }

    @Test
    public void deveCancelarAcao() {
        IAcao acao = AcaoFactory.obterAcao("Atacar");
        assertEquals("Ataque cancelado", acao.cancelar());
    }

    @Test
    public void deveRetornarErroParaAcaoInexistente() {
        try {
            AcaoFactory.obterAcao("Voar");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Ação inexistente", e.getMessage());
        }
    }
}