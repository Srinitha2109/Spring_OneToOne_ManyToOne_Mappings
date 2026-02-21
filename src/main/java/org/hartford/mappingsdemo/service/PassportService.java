package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Passport;
import org.hartford.mappingsdemo.model.Person;
import org.hartford.mappingsdemo.repository.PassportRepository;
import org.hartford.mappingsdemo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PassportService {
    @Autowired
    private PassportRepository passportRepository;

    @Autowired
    private PersonRepository personRepository;
    public List<Passport> findAll(){
        return passportRepository.findAll();
    }

    public Passport findById(Long id){
        return passportRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid Id.."));
    }

    public Passport addPassport(Passport passport){
//        Person p = passport.getPerson();
//        if(p==null){
//          return passportRepository.save(passport);
//        }
//        p=personRepository.save(p);
//        passport.setPerson(p);
        return passportRepository.save(passport);
    }

    public Person getPersonByPassportId(Long id){
        Passport passport = passportRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid Id.."));
        return passport.getPerson();
    }
    public Passport bindPersonToPassport(Long passportId,Long personid){
        Passport passport = passportRepository.findById(passportId).orElseThrow(()->new RuntimeException("Invalid Id.."));
        Person person = personRepository.findById(personid).orElseThrow(()->new RuntimeException("Invalid Id.."));
        passport.setPerson(person); //because in passport foreign key is available.
        return passportRepository.save(passport);
    }

    public void deletePassport(Long id){
        passportRepository.deleteById(id);
    }

    public Passport updatePassport(Long id, Passport passport){
        Passport existing = passportRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid Id.."));
        existing.setPassportNUmber(passport.getPassportNUmber());
        existing.setReleaseDate(passport.getReleaseDate());
        existing.setExpiryDate(passport.getExpiryDate());
        return passportRepository.save(existing);
    }

}
