package com.andres.reto.reto.Mapper;

import com.andres.reto.reto.DTOs.AddressInput;
import com.andres.reto.reto.Model.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "person", ignore = true)
    Address toEntity(AddressInput dto);
}