package com.ftr.ftr_user.controller;

import com.ftr.ftr_user.dto.UserDTO;
import com.ftr.ftr_user.exception.FTRUserException;
import com.ftr.ftr_user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/getUser/{id}")
    ResponseEntity<UserDTO> getUser(@PathVariable Long id) throws FTRUserException {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // Route for creating a new user
    @PostMapping("/createUser")
    ResponseEntity<String> createUser(@RequestBody UserDTO dto) throws FTRUserException {
        String msg = userService.createUser(dto);
        return ResponseEntity.ok(msg);
    }

    // TODO: Implement updateUser and deleteUser endpoints
    @PutMapping("/updateUser/{id}")
    ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserDTO dto) throws FTRUserException {
        String msg = userService.updateUser(id, dto);
        return ResponseEntity.ok(msg);
    }

    @DeleteMapping("/deleteUser/{id}")
    ResponseEntity<String> deleteUser(@PathVariable Long id) throws FTRUserException {
        String msg = userService.deleteUser(id);
        return ResponseEntity.ok(msg);
    }
}
