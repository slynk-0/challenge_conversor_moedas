import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scn = new Scanner(System.in);

        while (true) {
            System.out.println("""
                \nBem vindo(a) ao conversor de moedas. Selecione uma opção:
                1 - Dólar -> Peso argentino
                2 - Peso argentino -> Dólar
                3 - Dólar -> Real
                4 - Real -> Dólar
                5 - Dólar -> Peso colombiano
                6 - Peso colombiano -> Dólar
                7 - Histórico de conversões
                8 - Sair""");

            int opcao_resultado = scn.nextInt();

            if (opcao_resultado == 8) {
                System.out.println("Execução finalizada.");
                break;
            }

            if (opcao_resultado != 7){
                System.out.println("Insira o valor que deseja.");

                Definicao_endereco endereco = new Definicao_endereco(opcao_resultado);
                Convertor convertor = new Convertor(opcao_resultado);
            }else {
                try {
                    BufferedReader reader = new BufferedReader(new FileReader("historico.txt"));
                    String linha;
                    while ((linha = reader.readLine()) != null){
                        System.out.println(linha);
                    }
                    if (reader.read() < 5){
                        throw new HistoricoVazioException("");
                    }
                }catch (FileNotFoundException e){
                    System.out.println("Histórico não existente: " + e.getMessage());
                }catch (HistoricoVazioException e){
                    System.out.println("Histórico vazio. Faça novas conversões para preenchê-lo.");
                }
            }
        }
        scn.close();
    }
}


