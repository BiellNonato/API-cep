package com.Cep.API.controller;

import com.Cep.API.model.EnderecoCEP;
import com.Cep.API.service.Cepservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cep")
public class CepController {

    @Autowired
    private Cepservice servico;  // nome da classe é "service", por isso a variável foi chamada de "servico"

    @GetMapping("/{cep}")
    public EnderecoCEP getEndereco(@PathVariable String cep) {
        return servico.buscarEnderecoPorCep(cep);
    }
}
