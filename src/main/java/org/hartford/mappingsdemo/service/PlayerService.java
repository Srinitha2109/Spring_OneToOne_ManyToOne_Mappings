package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {
    @Autowired
    private PlayerRepository playerRepository;

    public Player addPlayer(Player player){
        return playerRepository.save(player);
    }

    public List<Player> findAll(){
        return playerRepository.findAll();
    }

    public Player findById(long id){
        return playerRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id..."));
    }

    public Team getTeamByPlayerId(long id){
        Player player = playerRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id..."));
        return player.getTeam();
    }

    public void deletePlayer(long id){
        playerRepository.deleteById(id);
    }

    public Player updatePlayer(long id, Player player){
        Player existing = playerRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id..."));
        existing.setFname(player.getFname());
        existing.setLname(player.getLname());
        return playerRepository.save(existing);
    }
}
