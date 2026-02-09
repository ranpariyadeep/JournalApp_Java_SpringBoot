package net.engineeringdigest.journalApp.repositrory;

import net.engineeringdigest.journalApp.JournalEntry.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JouranalEntryRepository  extends MongoRepository<JournalEntry, ObjectId> {

}
