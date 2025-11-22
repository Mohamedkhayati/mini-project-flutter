package com.med.football.controller;

import com.med.football.entity.Match;
import com.med.football.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @Autowired
    private MatchRepository matchRepository;

    @GetMapping
    public List<Match> getAll() {
        return matchRepository.findAll();
    }

    @GetMapping("/{id}")
    public Match getById(@PathVariable Long id) {
        return matchRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Match create(@RequestBody Match match) {
        return matchRepository.save(match);
    }

    @PutMapping("/{id}")
    public Match update(@PathVariable Long id, @RequestBody Match updated) {
        Match m = matchRepository.findById(id).orElseThrow();
        m.setDate(updated.getDate());
        m.setHomeTeam(updated.getHomeTeam());
        m.setAwayTeam(updated.getAwayTeam());
        m.setHomeScore(updated.getHomeScore());
        m.setAwayScore(updated.getAwayScore());
        return matchRepository.save(m);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matchRepository.deleteById(id);
    }
}
