package com.example.miapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.miapp.model.Game;

public interface GameRepository extends JpaRepository<Game, String> {
}
