package net.engineeringdigest.journalApp.Controller;


import net.engineeringdigest.journalApp.JournalEntry.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/_journal")
public class JournalEntryController {
private Map<ObjectId,JournalEntry> journalEntries = new HashMap();

@GetMapping
public List<JournalEntry> getAll(){
    return new ArrayList<>(journalEntries.values());
}

@PostMapping
public boolean createEntry(@RequestBody JournalEntry myEntry){
journalEntries.put(myEntry.getId(), myEntry);
return true;
}

@GetMapping("id/{myId}")
public JournalEntry getJournalEntryById(@PathVariable ObjectId myId){
   return journalEntries.get(myId);
}

@DeleteMapping("Id/{myId}")
public JournalEntry deleteEntryById(@PathVariable ObjectId myId){
    return journalEntries.remove(myId);
}

@PutMapping("/id/{myId}")
public JournalEntry updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry myEntry){
  return   journalEntries.put(myId,myEntry);
}
}
