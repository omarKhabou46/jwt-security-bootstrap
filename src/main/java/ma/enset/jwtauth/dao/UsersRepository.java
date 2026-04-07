package ma.enset.jwtauth.dao;

import ma.enset.jwtauth.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    Users findUsersByUserName(String userName);
}
