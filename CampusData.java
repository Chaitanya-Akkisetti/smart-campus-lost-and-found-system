package com.smartcampus.data;

import com.smartcampus.model.Item;

import java.io.*;
import java.util.ArrayList;

public final class CampusData {

    private static final String FILE_NAME = "campus-items.dat";

    private CampusData() {
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Item> load() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {
            Object data = input.readObject();

            if (data instanceof ArrayList<?>) {
                return (ArrayList<Item>) data;
            }

        } catch (IOException | ClassNotFoundException |
                 ClassCastException exception) {
            System.err.println("Could not load saved reports: "
                    + exception.getMessage());
        }

        return new ArrayList<>();
    }

    public static void save(ArrayList<Item> items) throws IOException {
        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {
            output.writeObject(items);
        }
    }
}
