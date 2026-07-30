package principal;


import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import modelos.Localizacao;
import modelos.LocalizacaoViaCEP;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException{
        Scanner leitura = new Scanner(System.in);
        String busca = "";
        List<Localizacao> localizacoes = new ArrayList<>();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        while (!busca.equalsIgnoreCase("sair")) {

            System.out.println("Digite o CEP que busca: ");
            busca = leitura.nextLine();

            if(busca.equalsIgnoreCase("sair")){
                break;
            }

            String endereco = "https://viacep.com.br/ws/" + busca + "/json/";
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build();
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                String json = response.body();
                System.out.println(json);


                LocalizacaoViaCEP meuCep = gson.fromJson(json, LocalizacaoViaCEP.class);
                System.out.println(meuCep);
                //try {
                Localizacao minhaLocalizacao = new Localizacao(meuCep);
                System.out.println("CEP convertido: ");
                System.out.println(minhaLocalizacao);

                localizacoes.add(minhaLocalizacao);

            } catch (NumberFormatException e) {
                System.out.println("Aconteceu um erro: ");
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Algum erro de argumento na busca, verifique o endereço da api");

            } finally {
                System.out.println("Finalizou!");
            }
        }
        System.out.println(localizacoes);

        FileWriter escrita = new FileWriter("filmes.json");
        escrita.write(gson.toJson(localizacoes));
        escrita.close();
        System.out.println("O programa finalizou corretamente!");
    }
}