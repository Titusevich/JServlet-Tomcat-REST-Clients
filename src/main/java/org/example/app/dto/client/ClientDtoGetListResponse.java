package org.example.app.dto.client;

import jakarta.servlet.http.HttpServletResponse;
import org.example.app.entity.Client;

import java.util.Collections;
import java.util.List;

public record ClientDtoGetListResponse(
        int statusCode,
        boolean success,
        String message,
        List<Client> clientList) {

    public static String SUCCESS_MESSAGE = "Client list has been fetched successfully.";
    public static String FAILURE_MESSAGE = "Client list has not been found!";

    public static ClientDtoGetListResponse of(
            boolean isClientListEmpty, List<Client> clientList) {
        if (isClientListEmpty)
            return new ClientDtoGetListResponse(
                    HttpServletResponse.SC_NOT_FOUND, false,
                    FAILURE_MESSAGE, Collections.emptyList()
            );
        else
            return new ClientDtoGetListResponse(
                    HttpServletResponse.SC_OK, true,
                    SUCCESS_MESSAGE, clientList
            );
    }
}
