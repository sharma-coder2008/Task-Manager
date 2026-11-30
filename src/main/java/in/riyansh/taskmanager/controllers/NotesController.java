package in.riyansh.taskmanager.controllers;

import in.riyansh.taskmanager.dto.CreateNoteResponseDTO;
import in.riyansh.taskmanager.dto.CreateNotesDTO;
import in.riyansh.taskmanager.entities.NoteEntity;
import in.riyansh.taskmanager.services.NoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks/{tasksId}/notes")
public class NotesController
{
    //Dependency Injection - Constructor Injection
    NoteService ns;
    public NotesController(NoteService ns) {
        this.ns = ns;
    }

    @GetMapping
    public ResponseEntity<List<NoteEntity>> getNotes(@PathVariable("tasksId") Integer tasksId)
    {
        var notes = ns.getNotesForTask(tasksId);
        System.out.println("notes = " + notes);
        return ResponseEntity.ok(notes);
    }

    @PostMapping
    public ResponseEntity<CreateNoteResponseDTO> addNotes(@PathVariable("tasksId") Integer tasksId, @RequestBody CreateNotesDTO notes)
    {
        var note = ns.addNotesForTask(tasksId, notes.getTitle(), notes.getBody());
        return ResponseEntity.ok(new CreateNoteResponseDTO(tasksId, note));
    }
}
