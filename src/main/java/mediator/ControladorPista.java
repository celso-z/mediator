package mediator;

public class ControladorPista implements Controlador {
	private static ControladorPista instancia = new ControladorPista();

	private ControladorPista() {}

	public static ControladorPista getInstancia() {
		return instancia;
	}

	@Override
	public String autorizaPouso(String mensagem) {
		return "Pouso autorizado! Proceder pouso";
	}

	@Override
	public String recusaPouso(String mensagem) {
		return "Pouso recusado! Arremeter";
	}

	@Override
	public String aguardar(String mensagem) {
		return "Aguarde instruções.";
	}

}
