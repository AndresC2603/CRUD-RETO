package com.andres.reto.reto.Mapper;

import com.andres.reto.reto.DTOs.PersonInput;
import com.andres.reto.reto.Model.Person;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-29T00:23:03-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-java-compiler-worker-9.5.1.jar, environment: Java 21.0.11 (Ubuntu)"
)
@Component
public class PersonMapperImpl implements PersonMapper {

    @Override
    public Person toEntity(PersonInput dto) {
        if ( dto == null ) {
            return null;
        }

        Person person = new Person();

        person.setName( dto.getName() );
        person.setEmail( dto.getEmail() );
        person.setPhone( dto.getPhone() );

        return person;
    }
}
