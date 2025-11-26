package mediator;

public class TorreControle {
	private static TorreControle instancia = new TorreControle();

	private TorreControle() {}

	public static TorreControle getInstancia() {
		return instancia;
	}

	public String enviarMensagem(String mensagem) {
		return "Mensagem recebida, resposta:\n"+
	    ">>" + ControladorPista.getInstancia().autorizaPouso(mensagem);
	}

}
