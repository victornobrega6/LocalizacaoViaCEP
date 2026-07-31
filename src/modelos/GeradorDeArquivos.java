package modelos;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class GeradorDeArquivos {

    public void salvaArquivoJson(LocalizacaoViaCEP localizacao) throws IOException{
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter escrita = new FileWriter(localizacao.cep() + ".json");
        escrita.write(gson.toJson(localizacao));
        escrita.close();
    }
}
