package in.riyansh.taskmanager.controllers;

import in.riyansh.taskmanager.dto.CreateTaskDTO;
import in.riyansh.taskmanager.dto.ErrorResponseDTO;
import in.riyansh.taskmanager.dto.TaskResponseDTO;
import in.riyansh.taskmanager.dto.UpdateTaskDTO;
import in.riyansh.taskmanager.entities.TaskEntity;
import in.riyansh.taskmanager.services.NoteService;
import in.riyansh.taskmanager.services.TaskService;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController
{
    //Dependency Injection - Constructor Injection
    private final TaskService taskService;
    private final NoteService noteService;
    private final ModelMapper modelMapper = new ModelMapper();

    public TaskController(TaskService taskService, NoteService noteService)
    {
        this.taskService = taskService;
        this.noteService = noteService;
    }

    //Dependency Injection - Field Injection
    //@Autowired
    //TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskEntity>> getTasks()
    {
        var tasks = taskService.getTasks();
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{myId}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable int myId)
    {
        var task = taskService.getTaskById(myId);
        var notes = noteService.getNotesForTask(myId);
        if(task == null) {
            return ResponseEntity.notFound().build();
        }
        var taskResponse = modelMapper.map(task, TaskResponseDTO.class);
        taskResponse.setNotes(notes);
        return ResponseEntity.ok(taskResponse);
    }

    @PostMapping
    public ResponseEntity<TaskEntity> addTasks(@RequestBody CreateTaskDTO body) throws ParseException
    {
        taskService.addTask(body.getTitle(), body.getDescription(), body.getDeadline(), body.completed);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{myId}")
    public ResponseEntity<TaskEntity> updateTask(@PathVariable Integer myId, @RequestBody UpdateTaskDTO body) throws ParseException {
        var task = taskService.updateTaskById(myId, body.getTitle(), body.getDescription(), body.getDeadline(), body.completed);
        if(task == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(task);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleErrors(ParseException e)
    {
        if(e instanceof ParseException)
        {
            return ResponseEntity.badRequest().body(new ErrorResponseDTO("Invalid Date Format"));
        }
        e.printStackTrace();
        return ResponseEntity.internalServerError().body(new ErrorResponseDTO("Internal Server Error"));
    }
}
