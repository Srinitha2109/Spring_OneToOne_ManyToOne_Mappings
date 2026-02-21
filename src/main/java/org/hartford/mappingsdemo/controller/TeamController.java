package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    TeamService teamService;
    @PostMapping
    public Team addTeam(@RequestBody Team team){
        return teamService.addTeam(team);
    }

    @GetMapping
    public List<Team> getTeam(){
        return teamService.findAll();
    }

    @GetMapping("/{id}")
    public Team getTeamById(@PathVariable long id){
        return teamService.findTeamById(id);
    }

    @GetMapping("/player/{id}")
    public List<Player> findPlayerByTeamId(@PathVariable long id){
        return teamService.findPlayerByTeamId(id);
    }

    @PutMapping
    public Team updateTeamById(long id,Team team){
        return teamService.updateTeamById(id,team);
    }

    @DeleteMapping("/{id}")
    public void deleteTeamByid(@PathVariable long id){
        teamService.deleteTeamByid(id);
    }


}
