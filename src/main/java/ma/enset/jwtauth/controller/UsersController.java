package ma.enset.jwtauth.controller;


import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import ma.enset.jwtauth.entity.Users;
import ma.enset.jwtauth.service.UsersService;
import ma.enset.jwtauth.utils.JwtUtils;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsersController {

    private UsersService usersService;
    private AuthenticationManager authenticationManager;
    private JwtUtils jwtUtils;

    public UsersController(UsersService usersService, AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
        this.usersService = usersService;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }


    @PostMapping("/register")
    public ResponseEntity<Users> register(@RequestBody Users users) {
        return new ResponseEntity<>(usersService.register(users), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Users users) {
       try {
           Authentication authentication = authenticationManager.authenticate(
                   new UsernamePasswordAuthenticationToken(
                           users.getUserName(), users.getPassword(),
                           List.of(new SimpleGrantedAuthority("ROLE_"+users.getRole())))
           );

           return new ResponseEntity<>(jwtUtils.generateToken(users.getUserName()), HttpStatus.OK);
       }catch (Exception e) {
           throw e;
       }
    }

    @PatchMapping("/enable/{id}")
    public ResponseEntity<Users> enableUsers(@PathVariable long id,@RequestParam boolean active) {
        return new ResponseEntity<>(usersService.enableUser(id,active), HttpStatus.OK);
    }

}
