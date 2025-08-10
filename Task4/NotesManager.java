import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NotesManager {
    private List<Note> notes = new ArrayList<>();

    public NotesManager() {
        try {
            notes = FileManager.loadNotes();
        } catch (IOException e) {
            System.out.println("No saved notes found.");
        }
    }

    public void addNote(String title, String text) {
        notes.add(new Note(title, text));
        saveAllNotes();
    }

    public void viewNotes() {
        if (notes.isEmpty()) {
            System.out.println("No notes to show.");
            return;
        }
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((i + 1) + ". " + notes.get(i));
        }
    }

    public void deleteNote(int noteId) {
        if (noteId < 1 || noteId > notes.size()) {
            System.out.println("Invalid note number.");
            return;
        }
        notes.remove(noteId - 1);
        saveAllNotes();
    }

    private void saveAllNotes() {
        try {
            FileManager.saveNotes(notes, false);
        } catch (IOException e) {
            System.out.println("Error saving notes: " + e.getMessage());
        }
    }

    public int getNoteCount() {
        return notes.size();
    }
}
