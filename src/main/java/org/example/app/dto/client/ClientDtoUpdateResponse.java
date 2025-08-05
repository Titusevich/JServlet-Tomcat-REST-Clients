package org.example.app.dto.client;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.Client;

public record ClientDtoUpdateResponse(
        int statusCode,
        boolean success,
        String message,
        Client client) {

    public static final String SUCCESS_MESSAGE =
            "Client with id %s has been updated successfully.";
    public static final String FAILURE_MESSAGE =
            "Client with id %s has not been found!";

    public static ClientDtoUpdateResponse of(Long id, boolean isClientFound, Client client) {
        if (isClientFound)
            return new ClientDtoUpdateResponse(
                    HttpServletResponse.SC_OK, true,
                    SUCCESS_MESSAGE.formatted(id), client
            );
        else
            return new ClientDtoUpdateResponse(
              HttpServletResponse.SC_NOT_FOUND, false,
              FAILURE_MESSAGE.formatted(id), null
            );
    }
}
