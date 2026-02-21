package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    @Autowired
    PersonRepository personRepository;

    public List<Person> findAll(){
        return personRepository.findAll();
    }

    public Person add(Person person){
        return personRepository.save(person);
    }

    public Person getPersonById(Long id){
        return personRepository.findById(id).orElse(null);
    }

    public Passport getPassportByPersonId(Long id){
        Person p = personRepository.findById(id).orElseThrow(()-> new RuntimeException("Invalid id.."));
        return p.getPassport();
    }


}
