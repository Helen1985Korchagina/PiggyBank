import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class HistoryEntry {
    private String description;
    private LocalDateTime timestamp;

    public HistoryEntry(String description) {
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return "[" + timestamp.format(formatter) + "] " + description;
    }
}

