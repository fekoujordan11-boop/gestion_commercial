package com.jas.erp.user.controller;


import com.jas.erp.user.DTO.UserDTO;
import com.jas.erp.user.DTO.UserResponse;
import com.jas.erp.user.DTO.UserUpdateResponse;
import com.jas.erp.user.model.UserEntity;
import com.jas.erp.user.service.impl.UserServiceImpl;
import com.jas.erp.user.service.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;
    private final UserServiceImpl userServiceImpl;


    @PostConstruct
    public void initRoleAndUser() {
        userServiceImpl.initRoleAndUser();
    }

    @PostMapping({"/registerNewUser"})
    public UserResponse registerNewUser(@Valid @RequestBody UserDTO user) {
        return userService.registerNewUser(user);
    }

    @PreAuthorize("hasRole('Admin') or hasRole('user')")
    @PutMapping("/update/{id}")
    public UserUpdateResponse updateUser(@RequestBody UserDTO userDTO, @PathVariable Long id){
        return userService.UpdateUser(userDTO,id);
    }

    @PatchMapping("/resetPassword")
    public void resetPassword(@RequestParam String email , @RequestParam String newPassword){
        userService.resetPassWord(email, newPassword);
    }
    @PreAuthorize("hasRole('Admin')")
    @GetMapping("/allUser")
    public List<UserEntity> getAllUser(){
        return userService.getAllUser();
    }

    @PreAuthorize("hasRole('Admin')")
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }

}
