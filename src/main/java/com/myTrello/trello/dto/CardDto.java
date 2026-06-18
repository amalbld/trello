package com.myTrello.trello.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CardDto {

    private Long CardId;

    private String title;

    private String description;

    private Long position;

    private LocalDateTime dueDate;

    private String priority;

    private AssignedDto assignedDto;

    private Long listId;

    private LocalDateTime createdAt;

}
