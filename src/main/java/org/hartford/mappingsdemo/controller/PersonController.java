package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/persons")
public class PersonController {
    @Autowired
    PersonService personService;

    @PostMapping
    public Person addPerson(@RequestBody Person person){
        return personService.add(person);
    }

    @GetMapping
    public List<Person> getAll(){
        return personService.findAll();
    }

    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable Long id){
        return personService.getPersonById(id);
    }

    @GetMapping("/passport/{id}")
    public Passport getPassportByPersonId(@PathVariable Long id){
        return personService.getPassportByPersonId(id);
    }



}
