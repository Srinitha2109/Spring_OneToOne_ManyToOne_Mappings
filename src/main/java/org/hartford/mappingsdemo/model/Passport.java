package org.hartford.mappingsdemo.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String passportNumber;
    private Date releaseDate;
    private Date expiryDate;
    @OneToOne(cascade = CascadeType.ALL)  //persit(on add cascade) remove(on delete cascade)  merge(on update cascade) detatch (on modifications)
    Person person;
        public Person getPerson() {
            return person;
        }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Passport(Long id, String passportNUmber, Date releaseDate, Date expiryDate) {
        this.id = id;
        this.passportNumber = passportNumber;
        this.releaseDate = releaseDate;
        this.expiryDate = expiryDate;
    }

    public Passport(String passportNUmber, Date releaseDate, Date expiryDate) {
        this.passportNumber = passportNUmber;
        this.releaseDate = releaseDate;
        this.expiryDate = expiryDate;
    }

    public Passport(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPassportNUmber() {
        return passportNumber;
    }

    public void setPassportNUmber(String passportNUmber) {
        this.passportNumber = passportNUmber;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

}
