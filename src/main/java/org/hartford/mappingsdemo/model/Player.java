package org.hartford.mappingsdemo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String fname;
    private String lname;
//    @JsonIgnore
    @ManyToOne
    private Team team;

    public Player(Team team, String lname, String fname, long id) {
        this.team = team;
        this.lname = lname;
        this.fname = fname;
        this.id = id;
    }

    public Player(Team team, String lname, String fname) {
        this.team = team;
        this.lname = lname;
        this.fname = fname;
    }
    public Player(){

    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
