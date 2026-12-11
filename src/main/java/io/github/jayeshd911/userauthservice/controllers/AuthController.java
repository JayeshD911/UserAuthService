package io.github.jayeshd911.userauthservice.controllers;

import io.github.jayeshd911.userauthservice.dtos.LoginRequestDTO;
import io.github.jayeshd911.userauthservice.dtos.SignupRequestDTO;
import io.github.jayeshd911.userauthservice.dtos.UserDTO;
import io.github.jayeshd911.userauthservice.models.User;
import io.github.jayeshd911.userauthservice.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    /*
    1) /signup - POST - Return type: ResponseEntity<UserDto>
    2) /login - POST - Return type: ResponseEntity<UserDto> - headers: JWT token
    */

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    ResponseEntity<UserDTO> signup(@RequestBody SignupRequestDTO signupRequest) {
        try {
            User user = authService.signup(signupRequest.getName(),
                    signupRequest.getPassword(),
                    signupRequest.getEmail());
            UserDTO userDTO = user.convertToUserDTO();

            return new ResponseEntity<>(userDTO, HttpStatus.CREATED);
        }
        catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    ResponseEntity<UserDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        try{
            User user = authService.login(loginRequest.getEmail(), loginRequest.getPassword());

            return new ResponseEntity<>(user.convertToUserDTO(), HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.UNAUTHORIZED);
        }


    }
}
