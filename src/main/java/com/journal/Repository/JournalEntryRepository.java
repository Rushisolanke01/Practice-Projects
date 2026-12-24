package com.journal.Repository;

import com.journal.Entity.JournalEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalEntryRepository
        extends JpaRepository<JournalEntry, Long> {
}