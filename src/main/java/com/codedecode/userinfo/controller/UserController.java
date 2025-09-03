package com.codedecode.userinfo.controller;

import com.codedecode.userinfo.dto.UserDTO;
import com.codedecode.userinfo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

@Autowired
    UserService userService;


    @PostMapping(
            value = "/adduser",
            consumes = "application/json",
            produces = "application/json"
    )
        public ResponseEntity<UserDTO> adduser(@RequestBody UserDTO userdto)

{
    UserDTO saveuser= userService.addUser(userdto);
    return new ResponseEntity<>(saveuser, HttpStatus.CREATED);
}

    @GetMapping("/fetchAllusers")
    public void fetchallRestaurents()
    {
        System.out.println("getting users");
    }
@GetMapping("/fetchUserById/{userId}")
public ResponseEntity<UserDTO> fetchUserDetailsById(@PathVariable Integer userId)
{
    return userService.fetchUserDetailsById(userId);
//    return restaurentService.fetchResturentById(id);

}
}
