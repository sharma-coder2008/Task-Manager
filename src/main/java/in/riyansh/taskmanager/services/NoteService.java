package in.riyansh.taskmanager.services;

import in.riyansh.taskmanager.entities.NoteEntity;
import in.riyansh.taskmanager.entities.TaskEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class NoteService
{
    private HashMap<Integer, TaskNotesHolder> taskNotesHolders = new HashMap<>();
    //Dependency Injection - Constructor Injection
    private TaskService taskService;
    public NoteService(TaskService taskService) {
        this.taskService = taskService;
    }

    private int notesId = 1;

    //Creating a class for holding a list of notes for a given task
    class TaskNotesHolder
    {
        protected int noteId = 1;
        protected ArrayList<NoteEntity> notes =  new ArrayList<>();
    }

    public List<NoteEntity> getNotesForTask(int taskId)
    {
        TaskEntity task = taskService.getTaskById(taskId);
        if(task == null)
        {
            return null;
        }
        if(taskNotesHolders.get(taskId)==null)
        {
            taskNotesHolders.put(taskId, new TaskNotesHolder());
        }
        return taskNotesHolders.get(taskId).notes;
    }

    public NoteEntity addNotesForTask(int taskId, String title, String body)
    {
        TaskEntity task = taskService.getTaskById(taskId);
        if(task == null)
        {
            return null;
        }
        if(taskNotesHolders.get(taskId)==null)
        {
            taskNotesHolders.put(taskId, new TaskNotesHolder());
        }

        TaskNotesHolder tnh = taskNotesHolders.get(taskId);   // fix: map se holder lo, naya mat banao

        NoteEntity note = new NoteEntity();
        note.setId(tnh.noteId);
        note.setTitle(title);
        note.setBody(body);

        tnh.noteId++;
        tnh.notes.add(note);
        return note;
    }
}