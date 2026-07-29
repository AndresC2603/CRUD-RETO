package com.andres.reto.reto.Controller;

import com.andres.reto.reto.DTOs.CreatePersonCompleteInput;
import com.andres.reto.reto.Model.Person;
import com.andres.reto.reto.Service.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")

public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping("/complete")
    public ResponseEntity<Person> saveComplete(@Valid @RequestBody CreatePersonCompleteInput input) {

        Person savedPerson = personService.saveComplete(input);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedPerson);
    }

    @GetMapping
    public ResponseEntity<List<Person>> findAll() {
        return ResponseEntity.ok(personService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> findById(@PathVariable Long id){

        return ResponseEntity.ok(personService.findById(id));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> update(
            @PathVariable Long id,
            @RequestBody @Valid CreatePersonCompleteInput input) {

        return ResponseEntity.ok(personService.update(id, input));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){

        personService.delete(id);

        return ResponseEntity.noContent().build();

    }
}