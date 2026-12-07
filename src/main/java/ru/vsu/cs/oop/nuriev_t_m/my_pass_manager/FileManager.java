package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {
    private final Gson gson = new Gson();
    private final CoderDecoder coder = new CoderDecoder();

    public void save(PasswordManager manager, String fileName) throws IOException {
        String json = gson.toJson(manager.getAllEntries());
        String encrypted = coder.encrypt(json);

        JsonObject fileData = new JsonObject();
        fileData.addProperty("data", encrypted);
        Files.writeString(Path.of(fileName), gson.toJson(fileData));
    }

    public PasswordManager load(String fileName) throws IOException {
        String fileContent = Files.readString(Path.of(fileName));

        JsonObject fileData = JsonParser.parseString(fileContent).getAsJsonObject();
        String encrypted = fileData.get("data").getAsString();
        String json = coder.decrypt(encrypted);
        PasswordEntry[] entries = gson.fromJson(json, PasswordEntry[].class);

        PasswordManager manager = new PasswordManager();

        for (PasswordEntry entry : entries) {
            manager.addEntry(entry);
        }

        return manager;
    }
}
