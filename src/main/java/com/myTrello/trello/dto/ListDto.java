package com.myTrello.trello.dto;

import com.myTrello.trello.entity.Card;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ListDto {

    private Long listId;

    private String title;

    private Long position;

    private Long boardId;

    private LocalDateTime createdAt;

    private List<CardDto> cards;
}
