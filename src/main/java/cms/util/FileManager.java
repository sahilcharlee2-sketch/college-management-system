package cms.util;

import cms.model.*;

import java.io.*;
import java.util.ArrayList;

/**
 * Handles reading and writing of all model data to/from files using serialization.
 * Satisfies the file persistence requirement.
 */
public class FileManager {

    private static final String DATA_DIR = "data/";

    static {
        new File(DATA_DIR).mkdirs();
    }

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> load(String filename) {
        File file = new File(DATA_DIR + filename);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<T>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static <T> void save(String filename, ArrayList<T> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_DIR + filename))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.err.println("Error saving " + filename + ": " + e.getMessage());
        }
    }
}
