package com.jas.erp.user.service.services;


import com.jas.erp.user.DTO.UserDTO;
import com.jas.erp.user.DTO.UserResponse;
import com.jas.erp.user.DTO.UserUpdateResponse;
import com.jas.erp.user.model.UserEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;

public interface UserService {

    UserResponse registerNewUser(UserDTO userDTO);
    UserUpdateResponse UpdateUser(UserDTO userDTO, Long id);
    void resetPassWord(String email,String newPassword);
    UserEntity suspendUser(String email)throws UsernameNotFoundException;
    List<UserEntity> getAllUser();
    void deleteUser(Long id);

}
