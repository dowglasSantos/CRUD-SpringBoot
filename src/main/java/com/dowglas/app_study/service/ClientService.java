package com.dowglas.app_study.service;

import com.dowglas.app_study.domain.Client;
import com.dowglas.app_study.dto.ClientRequest;
import com.dowglas.app_study.exception.ClientException;
import com.dowglas.app_study.repository.IClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    @Autowired
    IClientRepository clientRepository;

    Client client = new Client();
    List<Client> listClients;

    public Client saveClient(ClientRequest request) {
        if(request == null) {
            new ClientException("saveClient :: Client request is null");
        }

        client.setName(request.name());
        client.setEmail(request.email());

        clientRepository.save(client);

        return client;
    }

    public void deleteClient(Long id) {
        if(id == null) {
            new ClientException("deleteClient :: ID request is null");
        }

        clientRepository.deleteById(id);
    }

    public Client editClient(Long id, ClientRequest request) throws ClientException {
        Client entity = clientRepository.findById(id)
                .orElseThrow(() -> new ClientException("editClient :: Client not found"));
        entity.setName(request.name());
        entity.setEmail(request.email());

        clientRepository.save(entity);

        return entity;
    }

    public List<Client> listAllClients() {
        listClients = clientRepository.findAll();
        listClients.forEach(System.out::println);

        return listClients;
    }
}
