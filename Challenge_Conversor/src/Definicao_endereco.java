import java.io.IOException;

public class Definicao_endereco {

    public String getEndereco_api() {
        return endereco_api;
    }

    private String endereco_api = "https://v6.exchangerate-api.com/v6/febfbc2f3940eaca892fca4e/pair/";

    public Definicao_endereco(int opcao){
        switch (opcao){
            case 1:
                endereco_api += "usd/ars";
                break;
            case 2:
                endereco_api += "ars/usd";
                break;
            case 3:
                endereco_api += "usd/brl";
                break;
            case 4:
                endereco_api += "brl/usd";
                break;
            case 5:
                endereco_api += "usd/cop";
                break;
            case 6:
                endereco_api += "cop/usd";
                break;
        }
    }
}



