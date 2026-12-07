package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.ArrayList;
import java.util.List;

public class Storage{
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
}