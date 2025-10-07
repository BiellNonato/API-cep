package com.Cep.API.service;

import com.Cep.API.model.EnderecoCEP;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class Cepservice {

    public EnderecoCEP buscarEnderecoPorCep(String cep) {
        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        RestTemplate restTemplate = new RestTemplate();

        Map<String, String> response = restTemplate.getForObject(url, Map.class);

        if (response == null || response.get("erro") != null) {
            throw new RuntimeException("CEP não encontrado.");
        }

        EnderecoCEP endereco = new EnderecoCEP(
                response.get("logradouro"),
                response.get("bairro"),
                response.get("localidade"),
                response.get("uf")
        );  return endereco;

    }
}
