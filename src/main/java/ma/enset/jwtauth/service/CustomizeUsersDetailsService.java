package ma.enset.jwtauth.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import ma.enset.jwtauth.dao.UsersRepository;
import ma.enset.jwtauth.entity.Users;
import ma.enset.jwtauth.entity.UsersPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@NoArgsConstructor
public class CustomizeUsersDetailsService implements UserDetailsService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = usersRepository.findUsersByUserName(username);
        if (users == null) {
            throw new UsernameNotFoundException("user with username " + username + " not found");
        }
        return new UsersPrincipal(users);
    }
}
