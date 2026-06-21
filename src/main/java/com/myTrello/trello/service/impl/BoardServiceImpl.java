package com.myTrello.trello.service.impl;

import com.myTrello.trello.dto.BoardDto;
import com.myTrello.trello.dto.ListDto;
import com.myTrello.trello.entity.Board;
import com.myTrello.trello.entity.mapper.BoardMapper;
import com.myTrello.trello.exception.AlreadyExistsException;
import com.myTrello.trello.exception.ResourceNotFoundException;
import com.myTrello.trello.repository.BoardRepository;
import com.myTrello.trello.service.IBoardService;
import com.myTrello.trello.service.IListService;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class BoardServiceImpl implements IBoardService {

    private BoardRepository boardRepository;

    private IListService iListService;

    @Override
    public void createBoard(BoardDto boardDto) {
        Optional<Board> optionalBoard = boardRepository.findByBoardId(boardDto.getBoardId());
        if(optionalBoard.isPresent()){
            throw new AlreadyExistsException("Board already registered with given boardId");
        }
        Board board = BoardMapper.mapToBoard(new Board(),boardDto);
        boardRepository.save(board);

    }

    @Override
    public BoardDto fetchBoard(Long boardId) {
        Board board = boardRepository.findByBoardId(boardId).orElseThrow(
                ()-> new ResourceNotFoundException("Board", "boardId", boardId.toString())
        );
        BoardDto boardDto = BoardMapper.mapToBoardDto(new BoardDto(), board);

        List<ListDto> lists = iListService.fetchLists(boardId);
        boardDto.setLists(lists);
        return boardDto;
    }

    @Override
    public boolean updateBoard(BoardDto boardDto) {
        boolean isUpdated=false;
        if(boardDto != null){
            Board board = boardRepository.findByBoardId(boardDto.getBoardId()).orElseThrow(
                    ()-> new ResourceNotFoundException("Board", "boardId", boardDto.getBoardId().toString())
            );
            BoardMapper.mapToBoard(board, boardDto);
            boardRepository.save(board);
            isUpdated = true;

        }

        return isUpdated;
    }

    @Override
    public boolean deleteBoard(Long boardId) {
        Board board = boardRepository.findByBoardId(boardId).orElseThrow(
                ()-> new ResourceNotFoundException("Board", "boardId", boardId.toString())
        );
        boardRepository.deleteById(boardId);
        return true;
    }
}
