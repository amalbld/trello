package com.myTrello.trello.controller;

import com.myTrello.trello.dto.CardDto;
import com.myTrello.trello.dto.ResponseDto;
import com.myTrello.trello.service.ICardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/cards")
public class CardController {

    private ICardService iCardService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(@RequestBody CardDto cardDto){
        iCardService.createCard(cardDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "Card created successfully"));
    }

    @GetMapping("/fetch")
    public ResponseEntity<CardDto> fetchGard(@RequestParam Long cardId){
        CardDto cardDto = iCardService.fetchCard(cardId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateCard(@RequestBody CardDto cardDto){
        boolean isUpdated = iCardService.updateCard(cardDto);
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
    public ResponseEntity<ResponseDto> deleteCard(@RequestParam Long cardId){
        boolean isDeleted = iCardService.deleteCard(cardId);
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
