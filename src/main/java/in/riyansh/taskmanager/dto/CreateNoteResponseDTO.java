package in.riyansh.taskmanager.dto;

import in.riyansh.taskmanager.entities.NoteEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CreateNoteResponseDTO
{
    private int taskId;
    private NoteEntity note;
}
