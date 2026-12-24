
package com.journal.Controller;

import java.util.List;

import com.journal.Entity.JournalEntry;
import com.journal.Repository.JournalEntryRepository;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalEntryRepository journalEntryRepository;

    public JournalEntryController(
            JournalEntryRepository journalEntryRepository) {
        this.journalEntryRepository = journalEntryRepository;
    }

    // Get All Entries
    @GetMapping
    public List<JournalEntry> getAll() {
        return journalEntryRepository.findAll();
    }

    // Create Entry
    @PostMapping
    public JournalEntry createEntry(@RequestBody JournalEntry myEntry) {
        return journalEntryRepository.save(myEntry);
    }

    // Get Entry By ID
    @GetMapping("/Id/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable Long myId) {
        return journalEntryRepository.findById(myId).orElse(null);
    }

    // Delete Entry
    @DeleteMapping("/Id/{myId}")
    public String deleteJournalEntryById(@PathVariable Long myId) {
        journalEntryRepository.deleteById(myId);
        return "Deleted Successfully";
    }

    // Update Entry
    @PutMapping("/Id/{id}")
    public JournalEntry updateJournalEntryById(
            @PathVariable Long id,
            @RequestBody JournalEntry myEntry) {

        myEntry.setId(id);
        return journalEntryRepository.save(myEntry);
    }
}
