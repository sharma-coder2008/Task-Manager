package in.riyansh.taskmanager.dto;

import in.riyansh.taskmanager.entities.NoteEntity;

import java.util.Date;
import java.util.List;

public class TaskResponseDTO
{
    private int id;
    private String title;
    private String description;
    private Date deadline;
    private boolean completed;
    private List<NoteEntity> notes;
}
