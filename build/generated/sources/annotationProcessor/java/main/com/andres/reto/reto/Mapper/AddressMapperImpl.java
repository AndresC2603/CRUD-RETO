package com.andres.reto.reto.Mapper;

import com.andres.reto.reto.DTOs.AddressInput;
import com.andres.reto.reto.Model.Address;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-29T00:23:03-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-java-compiler-worker-9.5.1.jar, environment: Java 21.0.11 (Ubuntu)"
)
@Component
public class AddressMapperImpl implements AddressMapper {

    @Override
    public Address toEntity(AddressInput dto) {
        if ( dto == null ) {
            return null;
        }

        Address address = new Address();

        address.setCity( dto.getCity() );
        address.setDepartment( dto.getDepartment() );
        address.setStreet( dto.getStreet() );

        return address;
    }
}
