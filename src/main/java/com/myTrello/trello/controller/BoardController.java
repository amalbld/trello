package com.myTrello.trello.controller;

import com.myTrello.trello.dto.BoardDto;
import com.myTrello.trello.dto.ResponseDto;
import com.myTrello.trello.service.IBoardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/boards")
public class BoardController {

    private IBoardService iBoardService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createBoard(@RequestBody BoardDto boardDto){
        iBoardService.createBoard(boardDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "Board created successfully"));
    }

    @GetMapping("/fetch")
    public ResponseEntity<BoardDto> fetchBoard(@RequestParam Long boardId){
        BoardDto boardDto = iBoardService.fetchBoard(boardId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(boardDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateBoard(@RequestBody BoardDto boardDto){
        boolean isUpdated = iBoardService.updateBoard(boardDto);
        if(isUpdated){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Request processed successfully"));
        }else{
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto("417", "Update operation failed. Please try again"));
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteBoard(@RequestParam Long boardId){
        boolean isDeleted = iBoardService.deleteBoard(boardId);
        if(isDeleted){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Request processed successfully"));
        }else{
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto("417", "Delete operation failed. Please try again"));
        }
    }
}
