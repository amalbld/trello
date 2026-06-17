package com.myTrello.trello.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Board {

    @Id
    private Long boardId;

    private String name;

    private Long userId;

    private LocalDateTime createdAt;
}
