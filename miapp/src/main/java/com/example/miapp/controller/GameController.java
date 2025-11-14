package com.example.miapp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.miapp.model.Game;
import com.example.miapp.repository.GameRepository;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*") // Permite peticiones desde frontend
public class GameController {

    private final GameRepository gameRepository;
    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    // Obtener todos los juegos
    @GetMapping
    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    // Obtener juego por ID 
    @GetMapping("/{id}")
    public Game getGameById(@PathVariable String id) { // <-- ID es String
        return gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found"));
    }

    // Crear un nuevo juego
    @PostMapping
    public Game createGame(@RequestBody Game game) {
        return gameRepository.save(game);
    }

    // Actualizar un juego existente
    @PutMapping("/{id}")
    public Game updateGame(@PathVariable String id, @RequestBody Game gameDetails) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        game.setTitle(gameDetails.getTitle());
        game.setDescription(gameDetails.getDescription());
        game.setTags(gameDetails.getTags()); // String de tags
        game.setImageUrl(gameDetails.getImageUrl());
        game.setExternalLinks(gameDetails.getExternalLinks()); // String de links
        // No se permite cambiar el creatorRole o ID
        
        return gameRepository.save(game);
    }

    
    @DeleteMapping("/{id}")
    public void deleteGame(@PathVariable String id) { // <-- ID es String
        gameRepository.deleteById(id);
    }
}
