package com.myTrello.trello.entity.mapper;

import com.myTrello.trello.dto.UserDto;
import com.myTrello.trello.entity.User;

public class UserMapper {

    public static User mapToUser(User user, UserDto userDto){
        user.setUserId(userDto.getUserId());
        user.setEmail(userDto.getUserEmail());
        return user;
    }

    public static UserDto mapToUserDto(UserDto userDto, User user){
        userDto.setUserId(user.getUserId());
        userDto.setEmail(user.getEmail());
        return userDto;
    }
}
