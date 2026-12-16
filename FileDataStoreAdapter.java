package finalproject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Adapter: makes Java's file API (java.nio.file.Files, the adaptee)
 * look like the DataStore interface the repositories expect.
 */
public class FileDataStoreAdapter implements DataStore {

    @Override
    public String readAll(String file) {
        Path path = Paths.get(file);
        if (!Files.exists(path)) {
            return "";                         // first run: nothing saved yet
        }
        try {
            return new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataAccessException("Cannot read data file: " + file, e);
        }
    }

    @Override
    public void writeAll(String file, String data) {
        Path path = Paths.get(file);
        Path temp = Paths.get(file + ".tmp");
        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            // write a temp file first, so a failed save never damages the real file
            Files.write(temp, data.getBytes(StandardCharsets.UTF_8));
            Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new DataAccessException("Cannot save data file: " + file, e);
        }
    }
}