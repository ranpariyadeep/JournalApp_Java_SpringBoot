package net.engineeringdigest.journalApp.service;


import net.engineeringdigest.journalApp.JournalEntry.JournalEntry;
import net.engineeringdigest.journalApp.repositrory.JouranalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.jar.JarEntry;
@Component
public class JornalEntryService  {

    @Autowired
    private JouranalEntryRepository jouranalEntryRepository;


    public void saveEntry(JournalEntry journalEntry){
        jouranalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return jouranalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return jouranalEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id){
         jouranalEntryRepository.deleteById(id);
    }
}
