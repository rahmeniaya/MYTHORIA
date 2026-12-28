package com.example.player_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private LocalDate registrationDate;
    private boolean status;

    public Boolean getStatus() {
        return status;
    }

    public Boolean isStatus() {
        return status;
    }
}