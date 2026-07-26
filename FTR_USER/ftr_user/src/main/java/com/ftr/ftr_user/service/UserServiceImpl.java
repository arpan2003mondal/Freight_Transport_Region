package com.ftr.ftr_user.service;

import com.ftr.ftr_user.dto.UserDTO;
import com.ftr.ftr_user.entity.User;
import com.ftr.ftr_user.exception.FTRUserException;
import com.ftr.ftr_user.repository.UserRepository;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service(value = "userService")
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    //    @Autowired
    ModelMapper modelMapper = new ModelMapper();



    @Override
    public String createUser(UserDTO userDTO) throws FTRUserException {

        Optional<User> existingUser = userRepository.findByEmailId(userDTO.getEmailId());
        if (existingUser.isPresent()) {
            throw new FTRUserException("User already exists");
        }

//      User user = modelMapper.map(userDTO, User.class);

        User user = new User();
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setEmailId(userDTO.getEmailId());
        user.setMobileNumber(userDTO.getMobileNumber());
        user.setPassword(userDTO.getPassword());
        user.setNationality(userDTO.getNationality());
        user.setOfficeAddress(userDTO.getOfficeAddress());
        user.setPermanentAddress(userDTO.getPermanentAddress());
        user.setPassportNumber(userDTO.getPassportNumber());
        user.setPersonalIdentificationNumber(userDTO.getPersonalIdentificationNumber());

        userRepository.save(user);

        return "User created successfully";
    }

    @Override
    public UserDTO getUserById(Long id) throws FTRUserException {

        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            UserDTO userDTO = modelMapper.map(user, UserDTO.class);
            return userDTO;
        } else {
            throw new FTRUserException("User not found");
        }
    }

    @Override
    public String updateUser(Long id, UserDTO userDTO) throws FTRUserException {

        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setFirstName(userDTO.getFirstName());
            user.setLastName(userDTO.getLastName());
            user.setEmailId(userDTO.getEmailId());
            user.setMobileNumber(userDTO.getMobileNumber());
            user.setPassword(userDTO.getPassword());
            user.setNationality(userDTO.getNationality());
            user.setOfficeAddress(userDTO.getOfficeAddress());
            user.setPermanentAddress(userDTO.getPermanentAddress());
            user.setPassportNumber(userDTO.getPassportNumber());
            user.setPersonalIdentificationNumber(userDTO.getPersonalIdentificationNumber());

            userRepository.save(user);
            return "User updated successfully";
        } else {
            throw new FTRUserException("User not found");
        }
    }

    @Override
    public String deleteUser(Long id) throws FTRUserException {

        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            userRepository.delete(userOptional.get());
            return "User deleted successfully";
        } else {
            throw new FTRUserException("User not found");
        }
    }
}
