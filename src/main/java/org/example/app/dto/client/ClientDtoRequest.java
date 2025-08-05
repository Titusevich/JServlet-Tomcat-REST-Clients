package org.example.app.dto.client;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ClientDtoRequest(Long id, String firstName, String lastName, String nickInstagram,
                               String location, String departmentNovaPoshta,
                               String phone, String orders) {
}
