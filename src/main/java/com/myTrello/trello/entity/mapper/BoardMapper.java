package com.myTrello.trello.entity.mapper;

import com.myTrello.trello.dto.BoardDto;
import com.myTrello.trello.entity.Board;

public class BoardMapper {


    public static Board mapToBoard(Board board, BoardDto boardDto){
        board.setBoardId(boardDto.getBoardId());
        board.setName(boardDto.getName());
        board.setUserId(boardDto.getUserId());
        board.setCreatedAt(boardDto.getCreatedAt());
        return board;
    }

    public static BoardDto mapToBoardDto(BoardDto boardDto, Board board){
        boardDto.setBoardId(board.getBoardId());
        boardDto.setName(board.getName());
        boardDto.setUserId(board.getUserId());
        boardDto.setCreatedAt(board.getCreatedAt());
        return boardDto;
    }
}
