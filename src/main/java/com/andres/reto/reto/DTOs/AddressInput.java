package com.andres.reto.reto.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressInput {

    @NotBlank
    private String city;

    @NotBlank
    private String department;

    @NotBlank
    private String street;
}