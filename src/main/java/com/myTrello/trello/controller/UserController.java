package com.myTrello.trello.controller;

import com.myTrello.trello.dto.ResponseDto;
import com.myTrello.trello.dto.UserDto;
import com.myTrello.trello.entity.User;
import com.myTrello.trello.service.IUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/user")
public class UserController {

    private IUserService iUserService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createUser(@RequestBody User user){
        iUserService.createUser(user);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("201", "User created successfully"));
    }

    @GetMapping("/fetch")
    public ResponseEntity<UserDto> fetchUser(@RequestParam Long userId){
        UserDto userDto = iUserService.fetchUser(userId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateUser(@RequestBody User user){
        boolean isUpdated = iUserService.updateUser(user);
        if(isUpdated){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Request processed successfully"));
        }else{
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto("714", "Update operation failed. Please try again"));
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteUser(@RequestParam Long userId){
        boolean isDeleted = iUserService.deleteUser(userId);
        if(isDeleted){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200", "Request processed successfully"));
        }else{
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto("714", "Delete operation failed. Please try again"));
        }
    }
}
