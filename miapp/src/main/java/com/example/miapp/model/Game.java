package com.example.miapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "games") //esto es para que coincida con la BD de la app 
public class Game {

    @Id
    private String id; 

    private String title;
    private String description;
    private String tags; 

    private String imageUrl;
    private String externalLinks;
    private String creatorRole;
}