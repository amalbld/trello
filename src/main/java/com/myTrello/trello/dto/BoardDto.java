package com.myTrello.trello.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data @AllArgsConstructor
public class BoardDto {

    private Long boardId;

    private String name;

    private Long userId;

    private LocalDateTime createdAt;

    private List<ListDto> lists;
}
