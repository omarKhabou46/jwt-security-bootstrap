package ma.enset.jwtauth.controller;

import ma.enset.jwtauth.dao.JournalRepository;
import ma.enset.jwtauth.entity.Journal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/logs")
public class JournalController {
    @Autowired
    private JournalRepository journalRepository;

    @PreAuthorize("hasAuthority('READ')")
    @PostMapping
    public ResponseEntity<Journal> addJournal(@RequestBody Journal journal) {
        return new ResponseEntity<>(journalRepository.save(journal), HttpStatus.CREATED);
    }


    @GetMapping("{id}")
    @PostAuthorize("returnObject.body.performedBy == authentication.name")
    public ResponseEntity<Journal> getJournal(@PathVariable long id) {
        Journal journal = journalRepository.findById(id).get();
        journal.setPerformedBy(SecurityContextHolder.getContext().getAuthentication().getName());
        return new ResponseEntity<>(journalRepository.save(journal), HttpStatus.OK);
    }

    
}
