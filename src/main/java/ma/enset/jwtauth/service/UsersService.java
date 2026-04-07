package ma.enset.jwtauth.service;

import ma.enset.jwtauth.dao.UsersRepository;
import ma.enset.jwtauth.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersService {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
    private UsersRepository usersRepository;


    public Users register(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return usersRepository.save(user);
    }

    public List<Users> fetchAll() {
        return usersRepository.findAll();
    }

    public Users findUserByUsername(String username) {
        return usersRepository.findUsersByUserName(username);
    }


    public Users enableUser(long id, boolean active) {
        Users users = usersRepository.findById(id).get();
        users.setActive(active);
        return usersRepository.save(users);
    }

    @Autowired
    public void setUsersRepository(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }


}
