package modelos;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaCep {

    public LocalizacaoViaCEP buscaEndereco(String busca){
        URI endereco = URI.create("https://viacep.com.br/ws/" + busca + "/json/");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();

        try{
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), LocalizacaoViaCEP.class);
        }catch (Exception e){
            throw new RuntimeException("Não consegui obter o endereço a partir desse CEP.");
        }
    }

}
