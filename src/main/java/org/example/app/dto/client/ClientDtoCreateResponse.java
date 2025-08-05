package org.example.app.dto.client;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.Client;

public record ClientDtoCreateResponse(
        int statusCode,
        boolean success,
        String message,
        Client client) {

    public static final String SUCCESS_MESSAGE = "Client has been created successfully.";
    public static final String FAILURE_MESSAGE = "Client has not been created!";

    public static ClientDtoCreateResponse of(boolean isClientCreated, Client client) {
        if (isClientCreated)
            return new ClientDtoCreateResponse(
                    HttpServletResponse.SC_OK, true,
                    SUCCESS_MESSAGE, client
            );
        else
            return new ClientDtoCreateResponse(
                    HttpServletResponse.SC_NO_CONTENT, false,
                    FAILURE_MESSAGE, null
            );
    }
}
