package org.example.app.repository.client;

import org.example.app.dto.client.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.repository.BaseRepository;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends BaseRepository<Client, ClientDtoRequest> {
    @Override
    void save(ClientDtoRequest request);

    @Override
    Optional<List<Client>> getAll();

    @Override
    Optional<Client> getById(Long id);

    @Override
    void update(Long id, ClientDtoRequest request);

    @Override
    boolean deleteById(Long id);

    Optional<Client> getLastEntity();
}
