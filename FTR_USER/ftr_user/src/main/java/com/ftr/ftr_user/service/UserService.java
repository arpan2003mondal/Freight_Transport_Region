package com.ftr.ftr_user.service;

import com.ftr.ftr_user.dto.UserDTO;
import com.ftr.ftr_user.exception.FTRUserException;

public interface UserService {

    String createUser(UserDTO userDTO) throws FTRUserException;
    UserDTO getUserById(Long id) throws FTRUserException;
    String updateUser(Long id, UserDTO userDTO) throws FTRUserException;
    String deleteUser(Long id) throws FTRUserException;
}
