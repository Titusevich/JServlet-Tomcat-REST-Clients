package org.example.app.service.client;

import org.example.app.dto.client.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.repository.client.ClientRepository;
import org.example.app.repository.client.ClientRepositoryImpl;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ClientServiceImpl implements ClientService {

    private ClientRepository repository;

    @Override
    public Client create(ClientDtoRequest request) {
        Objects.requireNonNull(
                request, "Parameter [request] must not be null!");
        repository = new ClientRepositoryImpl();
        repository.save(request);
        return repository.getLastEntity().orElse(null);
    }

    @Override
    public List<Client> getAll() {
        repository = new ClientRepositoryImpl();
        return repository.getAll()
                .orElse(Collections.emptyList());
    }

    @Override
    public Client getById(Long id) {
        Objects.requireNonNull(id, "Parameter [id] must not be null!");
        repository = new ClientRepositoryImpl();
        return repository.getById(id)
                .orElse(null);
    }

    @Override
    public Client update(Long id, ClientDtoRequest request) {
        Objects.requireNonNull(request, "Parameter [request] must not be null!");
        repository = new ClientRepositoryImpl();
        if (id == null) {
            throw new IllegalArgumentException("Id must be provided!");
        }
        if (repository.getById(id).isPresent()) {
            repository.update(id, request);
        }
        return repository.getById(id)
                .orElse(null);
    }

    @Override
    public boolean deleteById(Long id) {
        Objects.requireNonNull(id, "Parameter [id] must not be null!");
        repository = new ClientRepositoryImpl();
        if (repository.getById(id).isPresent()) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
