import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Scanner;
import java.time.Clock;

public class Convertor extends Definicao_endereco{

    Scanner scn_valor = new Scanner(System.in);
    final double valor = scn_valor.nextDouble();

    HttpClient client = HttpClient.newHttpClient();

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(getEndereco_api()))
            .build();

    HttpResponse<String> response = client
            .send(request, HttpResponse.BodyHandlers.ofString());

    Clock clock = new Clock() {
        @Override
        public ZoneId getZone() {
            return null;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return null;
        }

        @Override
        public Instant instant() {
            return Instant.now();
        }
    };

    public Convertor(int opcao) throws IOException, InterruptedException {
        super(opcao);
        JsonElement elemento = JsonParser.parseString(response.body());
        JsonObject objectRoot = elemento.getAsJsonObject();
        double taxa = objectRoot.get("conversion_rate").getAsDouble();

        double conversao = valor*taxa;

        FileWriter file = new FileWriter("historico.txt", true);

        switch (opcao){
            case 1:
                String c1 = "\n"+valor + " dólares em pesos argentinos: " + conversao + " ARS\n";
                file.write(c1 += clock.instant().toString().substring(0,10));
                file.close();
                System.out.println(c1);
                break;
            case 2:
                String c2 = "\n"+valor + " pesos argentinos em dólares: " + conversao + " USD\n";
                file.write(c2 += clock.instant().toString().substring(0,10));
                file.close();
                System.out.println(c2);
                break;
            case 3:
                String c3 = "\n"+valor + " dólares em reais: " + conversao + " BRL\n";
                file.write(c3 += clock.instant().toString().substring(0,10));
                file.close();
                System.out.println(c3);
                break;
            case 4:
                String c4 = "\n"+valor + " reais em dólares: " + conversao + " USD\n";
                file.write(c4 += clock.instant().toString().substring(0,10));
                file.close();
                System.out.println(c4);
                break;
            case 5:
                String c5 = "\n"+valor + " dólares em pesos colombianos: " + conversao + " COP\n";
                file.write(c5 += clock.instant().toString().substring(0,10));
                file.close();
                System.out.println(c5);
                break;
            case 6:
                String c6 = "\n"+valor + " pesos colombianos em dólares: " + conversao + " USD\n";
                file.write(c6 += clock.instant().toString().substring(0,10));
                file.close();
                System.out.println(c6);
                break;
        }
    }
}
