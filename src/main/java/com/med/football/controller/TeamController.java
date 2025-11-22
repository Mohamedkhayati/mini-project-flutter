package com.med.football.controller;

import com.med.football.entity.Team;
import com.med.football.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamRepository teamRepository;

    @GetMapping
    public List<Team> getAll() {
        return teamRepository.findAll();
    }

    @GetMapping("/{id}")
    public Team getById(@PathVariable Long id) {
        return teamRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Team create(@RequestBody Team team) {
        return teamRepository.save(team);
    }

    @PutMapping("/{id}")
    public Team update(@PathVariable Long id, @RequestBody Team updated) {
        Team t = teamRepository.findById(id).orElseThrow();
        t.setName(updated.getName());
        t.setCity(updated.getCity());
        return teamRepository.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        teamRepository.deleteById(id);
    }
}
