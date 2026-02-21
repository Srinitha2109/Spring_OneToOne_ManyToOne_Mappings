package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {
    @Autowired
    private TeamRepository teamRepository;
    public Team addTeam(Team team){
        if(team.getPlayers() != null){
            for(Player player : team.getPlayers()){
                player.setTeam(team);
            }
        }
        return teamRepository.save(team);
    }
    public List<Team> findAll(){
        return teamRepository.findAll();
    }
    public Team findTeamById(Long id){
        return teamRepository.findById(id).orElse(null);
    }
    public List<Player> findPlayerByTeamId(long id){
        Team team = teamRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id..."));
        return team.getPlayers();
    }
    public Team updateTeamById(long id, Team team){
        Team t = teamRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id..."));
        t.setName(team.getName());
        return teamRepository.save(t);
    }

    public void deleteTeamByid(long id){
        teamRepository.deleteById(id);
    }
}
