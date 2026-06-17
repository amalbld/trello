package com.myTrello.trello.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Crad {

    @Id
    private Long CardId;

    private String title;

    private String description;

    private Long position;

    private Long listId;

    private Long assignedToId;

    private LocalDateTime dueDate;

    private LocalDateTime createdAt;
}
