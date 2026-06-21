package com.myTrello.trello.service;

import com.myTrello.trello.dto.UserDto;
import com.myTrello.trello.entity.User;

public interface IUserService {

    void createUser(User user);

    UserDto fetchUser(Long userId);

    boolean updateUser(User user);

    boolean deleteUser(Long userId);

}
