package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class PlayerController {

    @Value("${player.username}")
    private String playerName;

    @Value("${player.age}")
    private int playerAge;

    @Value("${player.address}")
    private String playerAdd;

    @GetMapping("/api/player")
    public String getPlayer() {
        return playerName + playerAge + playerAdd;
    }
    
}
