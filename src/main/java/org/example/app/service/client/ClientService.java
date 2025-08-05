package org.example.app.service.client;

import org.example.app.dto.client.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.service.BaseService;

import java.util.List;

public interface ClientService extends BaseService<Client, ClientDtoRequest> {

    @Override
    Client create(ClientDtoRequest request);

    @Override
    List<Client> getAll();

    @Override
    Client getById(Long id);

    @Override
    Client update(Long id, ClientDtoRequest request);

    @Override
    boolean deleteById(Long id);
}
