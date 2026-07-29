package com.andres.reto.reto.Mapper;

import com.andres.reto.reto.DTOs.PersonInput;
import com.andres.reto.reto.Model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", ignore = true)
    Person toEntity(PersonInput dto);
}