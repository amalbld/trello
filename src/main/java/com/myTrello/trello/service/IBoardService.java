package com.myTrello.trello.service;

import com.myTrello.trello.dto.BoardDto;

public interface IBoardService {

    void createBoard(BoardDto boardDto);

    BoardDto fetchBoard(Long boardId);

    boolean updateBoard(BoardDto boardDto);

    boolean deleteBoard(Long boardId);
}
