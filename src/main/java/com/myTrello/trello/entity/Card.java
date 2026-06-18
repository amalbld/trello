package com.myTrello.trello.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Card {

    @Id
    private Long CardId;

    private String title;

    private String description;

    private Long position;

    private LocalDateTime dueDate;

    private String priority;

    private Long assignedToId;

    private Long listId;

    private LocalDateTime createdAt;
}
