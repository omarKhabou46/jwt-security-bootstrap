package ma.enset.jwtauth.dao;

import ma.enset.jwtauth.entity.Journal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalRepository extends JpaRepository<Journal, Long> {
}
