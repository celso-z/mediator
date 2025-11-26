package mediator;

public class Piloto {
	public String enviarMensagem(String mensagem) {
        return TorreControle.getInstancia().enviarMensagem(mensagem);
    }

}
