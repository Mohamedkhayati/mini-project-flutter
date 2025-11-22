package com.med.football.controller;

import com.med.football.entity.Player;
import com.med.football.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    @Autowired
    private PlayerRepository playerRepository;

    @GetMapping
    public List<Player> getAll() {
        return playerRepository.findAll();
    }

    @GetMapping("/{id}")
    public Player getById(@PathVariable Long id) {
        return playerRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public Player create(@RequestBody Player player) {
        return playerRepository.save(player);
    }

    @PutMapping("/{id}")
    public Player update(@PathVariable Long id, @RequestBody Player updated) {
        Player p = playerRepository.findById(id).orElseThrow();
        p.setName(updated.getName());
        p.setAge(updated.getAge());
        p.setTeam(updated.getTeam());
        return playerRepository.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        playerRepository.deleteById(id);
    }
}
