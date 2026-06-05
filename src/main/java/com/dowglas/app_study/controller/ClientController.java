package com.dowglas.app_study.controller;

import com.dowglas.app_study.domain.Client;
import com.dowglas.app_study.dto.ClientRequest;
import com.dowglas.app_study.exception.ClientException;
import com.dowglas.app_study.service.ClientService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Clientes", description = "Operações de Clientes")
@RestController
@RequestMapping("/client")
public class ClientController {
    @Autowired
    private ClientService clientService;

    @PostMapping
    public Client save(@RequestBody ClientRequest request) {
        return clientService.saveClient(request);
    }

    @DeleteMapping("/{id}")
    public void removeClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }

    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody ClientRequest request) throws ClientException {
        return clientService.editClient(id, request);
    }

    @GetMapping
    public List<Client> findAll() {
        return clientService.listAllClients();
    }
}
