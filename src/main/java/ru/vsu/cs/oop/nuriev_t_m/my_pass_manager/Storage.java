package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Storage implements Iterable<String> {
    private List<String> files;

    public Storage() {
        files = new ArrayList<>();
    }

    public boolean addFile(String fileName) {
        if (files.contains(fileName)) {
            return false;
        }

        files.add(fileName);
        return true;
    }

    public String getFileWithIndex(int index) {
        if (index < 0 || index >= files.size()) {
            return null;
        }

        return files.get(index);
    }

    public String getFileWithName(String fileName) {
        for (String file : files) {
            if (file.equals(fileName)) {
                return file;
            }
        }

        return null;
    }

    public List<String> getFiles() {
        return List.copyOf(files);
    }

    @Override
    public Iterator<String> iterator() {
        return List.copyOf(files).iterator();
    }
}