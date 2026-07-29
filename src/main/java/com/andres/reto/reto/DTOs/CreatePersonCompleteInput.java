package com.andres.reto.reto.DTOs;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePersonCompleteInput {

    @Valid
    @NotNull
    private PersonInput person;

    @Valid
    @NotNull
    private AddressInput address;
}