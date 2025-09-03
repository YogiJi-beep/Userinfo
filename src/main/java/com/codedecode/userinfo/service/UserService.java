package com.codedecode.userinfo.service;

import com.codedecode.userinfo.dto.UserDTO;
import com.codedecode.userinfo.entity.User;
import com.codedecode.userinfo.mapper.UserMapper;
import com.codedecode.userinfo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.codedecode.userinfo.mapper.UserMapperUtil.toDTO;
import static com.codedecode.userinfo.mapper.UserMapperUtil.toEntity;

@Service
public class UserService {

    @Autowired
    UserRepo userrepo;


    public UserDTO addUser(UserDTO userdto) {

        User saveUser = userrepo.save(toEntity(userdto));
        return (toDTO(saveUser));
    }

    public ResponseEntity<UserDTO> fetchUserDetailsById(Integer Id) {

        Optional<User> fetchUser = userrepo.findById(Id);
        if (fetchUser.isPresent()) {
            return new ResponseEntity<>(toDTO(fetchUser.get()), HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
}