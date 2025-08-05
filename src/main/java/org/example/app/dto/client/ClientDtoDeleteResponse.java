package org.example.app.dto.client;

import jakarta.servlet.http.HttpServletResponse;

public record ClientDtoDeleteResponse(
        int statusCode,
        boolean success,
        String message) {

    public static final String SUCCESS_MESSAGE =
            "Client with id %s has been deleted successfully.";
    public static final String FAILURE_MESSAGE =
            "Client with id %s has not been found!";

    public static ClientDtoDeleteResponse of(Long id, boolean isClientFound) {
        if (isClientFound)
            return new ClientDtoDeleteResponse(
                    HttpServletResponse.SC_OK, true,
                    SUCCESS_MESSAGE.formatted(id)
            );
        else
            return new ClientDtoDeleteResponse(
                    HttpServletResponse.SC_NOT_FOUND, false,
                    FAILURE_MESSAGE.formatted(id)
            );
    }
}
