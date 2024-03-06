package com.jas.erp.user.service.impl;

import com.jas.erp.user.DTO.UserDTO;
import com.jas.erp.user.DTO.UserResponse;
import com.jas.erp.user.DTO.UserUpdateResponse;
import com.jas.erp.user.Exceptions.NotFoundRequestExceptions;
import com.jas.erp.user.Exceptions.UserRequestException;
import com.jas.erp.user.model.Roles;
import com.jas.erp.user.model.Status;
import com.jas.erp.user.model.UserEntity;
import com.jas.erp.user.repository.RoleRepository;
import com.jas.erp.user.repository.UserRepository;
import com.jas.erp.user.service.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
//franck
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public void initRoleAndUser() {

        Roles adminRole = new Roles();
        adminRole.setRoleName("Admin");
        adminRole.setRoleDescription("Admin role");
        roleRepository.save(adminRole);

        Roles userRoles = new Roles();
        userRoles.setRoleName("User");
        userRoles.setRoleDescription("Default role for newly created record");
        roleRepository.save(userRoles);

        UserEntity adminUser = new UserEntity();
        adminUser.setId(1L);
        adminUser.setEmail("admin123@gmail.com");
        adminUser.setPassword(getEncodedPassword("admin@pass"));
        adminUser.setUserFirstName("admin");
        adminUser.setStatus(Status.ACTIVE);
        adminUser.setUserLastName("admin");
        Set<Roles> adminRoles = new HashSet<>();
        adminRoles.add(adminRole);
        adminUser.setRoles(adminRoles);
        userRepository.save(adminUser);
    }

    @Override
    public UserResponse registerNewUser(UserDTO userDTO) {
        UserEntity user = new UserEntity();
        user.setEmail(userDTO.getEmail());
        if (!isValidEmail(userDTO.getEmail())) {
            throw new UserRequestException("L'adresse e-mail n'est pas valide.");
        }
        user.setCreationDate(userDTO.getCreationDate());
        user.setUserFirstName(userDTO.getUserFirstName());
        user.setUserLastName(userDTO.getUserLastName());
        user.setStatus(Status.ACTIVE);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        if (!userDTO.getPassword().equals(userDTO.getPasswordConfirm())) {
            throw new UserRequestException("Le mot de passe et la confirmation du mot de passe ne correspondent pas.");
        }

        Set<Roles> roles = new HashSet<>();
        if (userDTO.getRoleIds() != null) {
            for (Long roleId : userDTO.getRoleIds()) {
                Roles role = roleRepository.findById(roleId).orElseThrow(()-> new NotFoundRequestExceptions("role not found"));
                if (role != null) {
                    roles.add(role);
                }
            }
        }
        user.setRoles(roles);
        userRepository.save(user);

        UserResponse userResponse= new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(userDTO.getEmail());
        userResponse.setUserLastName(userDTO.getUserLastName());
        userResponse.setUserFirstName(userDTO.getUserFirstName());
        userResponse.setCreationDate(user.getCreationDate());
        if (roles != null) {
            for (Roles role : roles) {
                userResponse.addRole(role);
            }
        }
        return userResponse;
    }



    @Override
    public UserUpdateResponse UpdateUser(UserDTO userDTO, Long id) {
        UserEntity user = userRepository.findById(id).orElseThrow(()-> new NotFoundRequestExceptions("user not found"));
        user.setEmail(userDTO.getEmail());
        if (!isValidEmail(userDTO.getEmail())) {
            throw new UserRequestException("L'adresse e-mail n'est pas valide.");
        }
        user.setCreationDate(userDTO.getCreationDate());
        user.setUserFirstName(userDTO.getUserFirstName());
        user.setUserLastName(userDTO.getUserLastName());
        user.setStatus(Status.ACTIVE);
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        if (!userDTO.getPassword().equals(userDTO.getPasswordConfirm())) {
            throw new UserRequestException("Le mot de passe et la confirmation du mot de passe ne correspondent pas.");
        }

        Set<Roles> roles = new HashSet<>();
        if (userDTO.getRoleIds() != null) {
            for (Long roleId : userDTO.getRoleIds()) {
                Roles role = roleRepository.findById(roleId).orElseThrow(()-> new NotFoundRequestExceptions("role not found"));
                if (role != null) {
                    roles.add(role);
                }
            }
        }
        user.setRoles(roles);
        userRepository.save(user);

        UserUpdateResponse updateResponse= new UserUpdateResponse();
        updateResponse.setEmail(userDTO.getEmail());
        updateResponse.setUserFirstName(userDTO.getUserFirstName());
        updateResponse.setUserLastName(userDTO.getUserLastName());
        updateResponse.setRoleIds(userDTO.getRoleIds());
       return updateResponse;
    }

    @Override
    public void resetPassWord(String email, String newPassword) {
        UserEntity user = userRepository.findByEmail(email);
        if(user!=null){
            user.setPassword(getEncodedPassword(newPassword));
            userRepository.save(user);
        }else{
            throw new NotFoundRequestExceptions("user not found");
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }


    @Override
    public UserEntity suspendUser(String email)throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmail(email);
        if(user!= null){
          user.getRoles().clear();
          user.setStatus(Status.SUSPENDED);
        }
        else {
            throw new NotFoundRequestExceptions("user not found with email"+email);
        }
        return userRepository.save(user);
    }


    public String getEncodedPassword(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public List<UserEntity>  getAllUser(){
        return (List<UserEntity>) userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
}
