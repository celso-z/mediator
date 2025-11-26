package mediator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PilotoAviaoTest {

	@Test
	void deveElogiarSecretaria() {
		PilotoAviao piloto = new PilotoAviao();
		assertEquals("Mensagem recebida, resposta:\n" + ">>Pouso autorizado! Proceder pouso",
				piloto.enviarMensagem("Ótimo atendimento"));
	}

	@Test
	void deveReclamarSecretaria() {
		PilotoAviao piloto = new PilotoAviao();
		assertEquals("Mensagem recebida, resposta:\n" + ">>Pouso autorizado! Proceder pouso",
				piloto.enviarMensagem("Ótimo atendimento"));
	}

	@Test
	void deveSugerirSecretaria() {
		PilotoAviao piloto = new PilotoAviao();
		assertEquals("Mensagem recebida, resposta:\n" + ">>Pouso autorizado! Proceder pouso",
				piloto.enviarMensagem("Ótimo atendimento"));
	}

}
