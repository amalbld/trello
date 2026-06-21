package com.myTrello.trello.controller;

import com.myTrello.trello.dto.ListDto;
import com.myTrello.trello.dto.ResponseDto;
import com.myTrello.trello.service.IListService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/lists")
public class ListController {

    private IListService iListService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createList(@RequestBody ListDto listDto){
        iListService.createList(listDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "List created successfully"));
    }

    @GetMapping("/fetch")
    public ResponseEntity<ListDto> fetchList(@RequestParam Long listId){
        ListDto listDto = iListService.fetchList(listId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(listDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateList(@RequestBody ListDto listDto){
        boolean isUpdated = iListService.updateList(listDto);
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
    public ResponseEntity<ResponseDto> deleteList(@RequestParam Long listId){
        boolean isDeleted = iListService.deleteList(listId);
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
