import java.io.*;

public class HistoricoVazioException extends RuntimeException{

BufferedReader reader = new BufferedReader(new FileReader("historico.txt"));
String mensagem;

    public HistoricoVazioException(String mensagem) throws IOException {
        this.mensagem = mensagem;

    }
    @Override
    public String toString() {
        return mensagem;
    }
}
