package re.sision2.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Task {
    private int id ;
    private String Tile;
    private String description;
    private String priority;
    private String assignedTo;
}
