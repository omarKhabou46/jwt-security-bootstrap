package ma.enset.jwtauth.controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/private")
public class HelloController {

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping("/hello")
    public String sayHello() {
        return "hello omar cv";
    }


    @PostMapping
    @PreAuthorize("hasAuthority('WRITE')")
    public String updateMessage() {
        return "post method";
    }

    @DeleteMapping
    @PreAuthorize("hasAuthority('DELETE')")
    public String deleteMessage() {
        return "delete methode";
    }
}
