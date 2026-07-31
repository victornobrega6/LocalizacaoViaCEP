package principal;

import modelos.ConsultaCep;
import modelos.GeradorDeArquivos;
import modelos.LocalizacaoViaCEP;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitura = new Scanner(System.in);
        ConsultaCep consultaCep = new ConsultaCep();

        System.out.println("Digite um número de CEP para consulta: ");
        var busca = leitura.nextLine();

        try {

            LocalizacaoViaCEP novaLocalizacao = consultaCep.buscaEndereco(busca);
            System.out.println(novaLocalizacao);

            GeradorDeArquivos gerador = new GeradorDeArquivos();
            gerador.salvaArquivoJson(novaLocalizacao);

        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando a Aplição");
        }


    }
}