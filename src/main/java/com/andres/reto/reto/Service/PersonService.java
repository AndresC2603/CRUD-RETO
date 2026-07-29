package com.andres.reto.reto.Service;

import com.andres.reto.reto.DTOs.CreatePersonCompleteInput;
import com.andres.reto.reto.DTOs.PersonInput;
import com.andres.reto.reto.Mapper.AddressMapper;
import com.andres.reto.reto.Mapper.PersonMapper;
import com.andres.reto.reto.Model.Address;
import com.andres.reto.reto.Model.Person;
import com.andres.reto.reto.Repository.AddressRepository;
import com.andres.reto.reto.Repository.PersonRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonService {

    private final PersonRepository personRepository;
    private final AddressRepository addressRepository;
    private final PersonMapper personMapper;
    private final AddressMapper addressMapper;

    public PersonService(PersonRepository personRepository,
                         AddressRepository addressRepository,
                         PersonMapper personMapper,
                         AddressMapper addressMapper) {

        this.personRepository = personRepository;
        this.addressRepository = addressRepository;
        this.personMapper = personMapper;
        this.addressMapper = addressMapper;
    }

    @Transactional
    public Person saveComplete(CreatePersonCompleteInput dto) {

        Person person = personMapper.toEntity(dto.getPerson());

        Person savedPerson = personRepository.save(person);

        Address address = addressMapper.toEntity(dto.getAddress());

        address.setPerson(savedPerson);

        addressRepository.save(address);

        savedPerson.setAddress(address);

        return savedPerson;
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Person findById(Long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));
    }

    public Person update(Long id, PersonInput personInput) {

        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));

        person.setName(personInput.getName());
        person.setEmail(personInput.getEmail());
        person.setPhone(personInput.getPhone());

        return personRepository.save(person);
    }

    public void delete(Long id) {

        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));

        personRepository.delete(person);
    }

    public Person update(Long id, CreatePersonCompleteInput input) {

        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));

        person.setName(input.getPerson().getName());
        person.setEmail(input.getPerson().getEmail());
        person.setPhone(input.getPerson().getPhone());

        Address address = person.getAddress();

        address.setCity(input.getAddress().getCity());
        address.setDepartment(input.getAddress().getDepartment());
        address.setStreet(input.getAddress().getStreet());

        return personRepository.save(person);
    }
}