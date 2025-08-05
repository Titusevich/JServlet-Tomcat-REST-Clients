package org.example.app.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.app.dto.client.*;
import org.example.app.entity.Client;
import org.example.app.service.client.ClientService;
import org.example.app.service.client.ClientServiceImpl;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@WebServlet("/api/v1/clients/*")
public class ClientController extends HttpServlet {

    private ClientService service;
    private ObjectMapper objectMapper;
    private static final String CONTENT_TYPE = "application/json";

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.service = new ClientServiceImpl();
        objectMapper = new ObjectMapper();
        super.init(config);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try (ServletInputStream inputStream = req.getInputStream()) {
            ClientDtoRequest clientDtoRequest =
                    this.objectMapper.readValue(inputStream, ClientDtoRequest.class);
            Client client = this.service.create(clientDtoRequest);
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (client != null) {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoCreateResponse.of(true, client)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoCreateResponse.of(false, null)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        String[] uriParts = uri.split("/");
        String pathValue = uriParts[uriParts.length - 1];

        if (pathValue != null && !pathValue.isEmpty() && !pathValue.equals("clients")) {
            Long id = Long.parseLong(pathValue);
            Client client = this.service.getById(id);
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (client != null) {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoGetByIdResponse.of(id, true, client)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoGetByIdResponse.of(id, false, null)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            }
        }
        if (pathValue != null && pathValue.equals("clients")) {
            List<Client> clientList = this.service.getAll();
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (clientList.isEmpty()) {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoGetListResponse.of(
                                true, Collections.emptyList())
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoGetListResponse.of(false, clientList)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            }
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        String[] uriParts = uri.split("/");
        String pathValue = uriParts[uriParts.length - 1];

        if (pathValue != null && !pathValue.isEmpty()) {
            try (ServletInputStream inputStream = req.getInputStream()) {
                Long clientIdToUpdate = Long.parseLong(pathValue);
                ClientDtoRequest clientDtoRequest =
                        this.objectMapper.readValue(inputStream, ClientDtoRequest.class);
                Client clientToUpdate = service.getById(clientIdToUpdate);
                if (clientToUpdate != null) {
                    Client clientUpdated =
                            this.service.update(clientIdToUpdate, clientDtoRequest);
                    String json = this.objectMapper.writeValueAsString(
                            ClientDtoUpdateResponse.of(
                                    clientIdToUpdate, true, clientUpdated)
                    );
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.setContentType(CONTENT_TYPE);
                    resp.setContentLength(json.length());
                    try (ServletOutputStream outputStream = resp.getOutputStream()) {
                        outputStream.println(json);
                        outputStream.flush();
                    }
                } else {
                    String json = this.objectMapper.writeValueAsString(
                            ClientDtoUpdateResponse.of(
                                    clientIdToUpdate, false, null)
                    );
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.setContentType(CONTENT_TYPE);
                    resp.setContentLength(json.length());
                    try (ServletOutputStream outputStream = resp.getOutputStream()) {
                        outputStream.println(json);
                        outputStream.flush();
                    }
                }
            }
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String uri = req.getRequestURI();
        String[] uriParts = uri.split("/");
        String pathValue = uriParts[uriParts.length - 1];

        if (pathValue != null && !pathValue.isEmpty()) {
            Long clientIdToDelete = Long.parseLong(pathValue);
            boolean isUserDeleted = this.service.deleteById(clientIdToDelete);
            String json;
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.setContentType(CONTENT_TYPE);
            if (isUserDeleted) {
                json = this.objectMapper.writeValueAsString(
                        ClientDtoDeleteResponse.of(clientIdToDelete, true)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            } else {
                json = this.objectMapper.writeValueAsString(
                  ClientDtoDeleteResponse.of(clientIdToDelete, false)
                );
                resp.setContentLength(json.length());
                try (ServletOutputStream outputStream = resp.getOutputStream()) {
                    outputStream.println(json);
                    outputStream.flush();
                }
            }
        }
    }
}
