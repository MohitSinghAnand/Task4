import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String fileName = "notes.txt";

    public static void saveNotes(List<Note> notes, boolean append) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, append))) {
            for (Note note : notes) {
                String saveNote = note.getTitle() + "::" + note.getText();
                writer.write(saveNote);
                writer.newLine();
            }
        }
    }

    public static List<Note> loadNotes() throws IOException {
        List<Note> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] lines = line.split("::");
                String title = lines[0];
                String text = "";
                if (lines.length > 1) {
                    text = lines[1];
                }
                Note note = new Note(title, text);
                list.add(note);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

}