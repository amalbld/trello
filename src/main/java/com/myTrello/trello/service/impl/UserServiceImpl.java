package com.myTrello.trello.service.impl;

import com.myTrello.trello.dto.UserDto;
import com.myTrello.trello.entity.User;
import com.myTrello.trello.entity.mapper.UserMapper;
import com.myTrello.trello.exception.AlreadyExistsException;
import com.myTrello.trello.exception.ResourceNotFoundException;
import com.myTrello.trello.repository.UserRepository;
import com.myTrello.trello.service.IUserService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    private UserRepository userRepository;

    @Override
    public void createUser(User user) {
        Optional<User> optionalUser = userRepository.findByUserId(user.getUserId());
        if(optionalUser.isPresent()){
            throw new AlreadyExistsException("User already registered with given userId");
        }
        userRepository.save(user);
    }

    @Override
    public UserDto fetchUser(Long userId) {
        User user = userRepository.findByUserId(userId).orElseThrow(
                ()-> new ResourceNotFoundException("User", "userId", userId.toString())
        );
        UserDto userDto = UserMapper.mapToUserDto(new UserDto(), user);
        return userDto;
    }

    @Override
    public boolean updateUser(User user) {
        boolean isUpdated = false;

        if(user != null){
            Optional<User> optionalUser = userRepository.findByUserId(user.getUserId()).orElseThrow(
                    ()-> new ResourceNotFoundException("User", "userId", user.getUserId().toString())
            );
            userRepository.save(user);
            isUpdated = true;
        }

        return isUpdated;
    }

    @Override
    public boolean deleteUser(Long userId) {
        User user = userRepository.findByUserId(userId).orElseThrow(
                ()-> new ResourceNotFoundException("User", "userId", userId.toString())
        );
        userRepository.deleteById(userId);
        return true;
    }
}
