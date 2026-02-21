package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {
    @Autowired
    private PlayerService playerService;

    @PostMapping
    public Player addPlayer(@RequestBody Player player){
        return playerService.addPlayer(player);
    }

    @GetMapping
    public List<Player> getAll(){
        return playerService.findAll();
    }

    @GetMapping("/{id}")
    public Player findById(@PathVariable long id){
        return playerService.findById(id);
    }

    @GetMapping("/team/{id}")
    public Team getTeamByPlayerId(@PathVariable long id){
        return playerService.getTeamByPlayerId(id);
    }

    @PutMapping("/update/{id}")
    public Player updatePlayer(@PathVariable long id, @RequestBody Player player){
        return playerService.updatePlayer(id, player);
    }

    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable long id){
        playerService.deletePlayer(id);
    }
}
