package com.andres.reto.reto.Config;

import com.andres.reto.reto.Model.Address;
import com.andres.reto.reto.Model.Person;
import com.andres.reto.reto.Repository.AddressRepository;
import com.andres.reto.reto.Repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(PersonRepository personRepository,
                               AddressRepository addressRepository) {

        return args -> {

            if (personRepository.count() == 0) {

                Person person1 = new Person();
                person1.setName("Juan Pelaez");
                person1.setEmail("juan@gmail.com");
                person1.setPhone("300123456");
                person1 = personRepository.save(person1);

                Address address1 = new Address();
                address1.setCity("Bogotá");
                address1.setDepartment("Cundinamarca");
                address1.setStreet("Calle 100 #15-20");
                address1.setPerson(person1);
                addressRepository.save(address1);

                person1.setAddress(address1);


                Person person2 = new Person();
                person2.setName("Maria Rodriguez");
                person2.setEmail("maria@gmail.com");
                person2.setPhone("301987654");
                person2 = personRepository.save(person2);

                Address address2 = new Address();
                address2.setCity("Medellín");
                address2.setDepartment("Antioquia");
                address2.setStreet("Carrera 45 #20-18");
                address2.setPerson(person2);
                addressRepository.save(address2);

                person2.setAddress(address2);


                Person person3 = new Person();
                person3.setName("Carlos Ramirez");
                person3.setEmail("carlos@gmail.com");
                person3.setPhone("302456789");
                person3 = personRepository.save(person3);

                Address address3 = new Address();
                address3.setCity("Cali");
                address3.setDepartment("Valle del Cauca");
                address3.setStreet("Avenida 6 #34-12");
                address3.setPerson(person3);
                addressRepository.save(address3);

                person3.setAddress(address3);


                Person person4 = new Person();
                person4.setName("Laura Martinez");
                person4.setEmail("laura@gmail.com");
                person4.setPhone("303654987");
                person4 = personRepository.save(person4);

                Address address4 = new Address();
                address4.setCity("Barranquilla");
                address4.setDepartment("Atlántico");
                address4.setStreet("Calle 72 #50-30");
                address4.setPerson(person4);
                addressRepository.save(address4);

                person4.setAddress(address4);
            }

        };
    }

}