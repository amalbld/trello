package com.myTrello.trello.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class List {

    @Id
    private Long listId;

    private String title;

    private Long position;

    private Long boardId;

    private LocalDateTime createdAt;


}
