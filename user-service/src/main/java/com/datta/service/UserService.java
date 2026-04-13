package com.datta.service;

import com.datta.exception.UserException;
import com.datta.modal.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getUsers();
    void deleteUserById(Long id) throws UserException;
    User updateUser(Long id, User user) throws UserException;
    User getUserFromJwt(String jwt) throws Exception;


}
