package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.repository.PassportRepository;
import org.hartford.mappingsdemo.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passports")
public class PassportController {

    @Autowired
    private PassportService passportService;
    @PostMapping
    public Passport addPassport(@RequestBody Passport passport){
        return passportService.addPassport(passport);
    }
    @GetMapping
    public List<Passport> getAll(){
        return passportService.findAll();
    }

    @GetMapping("/{id}")
    public Passport findById(@PathVariable Long id){
        return passportService.findById(id);
    }

    @GetMapping("/person/{id}")
    public Person getPersonByPassportId(@PathVariable Long id){
        return passportService.getPersonByPassportId(id);
    }

    @PutMapping("/bind/{passportId}/{personid}")
    public Passport bindPersonToPassport(@PathVariable Long passportId,@PathVariable Long personid){
        return passportService.bindPersonToPassport(passportId,personid);
    }

    @PutMapping("/update/{id}")
    public Passport updatePassport(@PathVariable Long id, @RequestBody Passport passport){
        return passportService.updatePassport(id, passport);
    }

    @DeleteMapping("/{id}")
    public void deletePassport(@PathVariable Long id){
        passportService.deletePassport(id);
    }

}
