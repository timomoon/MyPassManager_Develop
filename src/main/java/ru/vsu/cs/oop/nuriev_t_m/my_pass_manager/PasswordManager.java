package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PasswordManager implements Iterable<PasswordEntry> {
    private List<PasswordEntry> entries;

    public PasswordManager() {
        entries = new ArrayList<>();
    }

    public void addEntry(PasswordEntry entry) {
        entries.add(entry);
    }

    public void removeEntry(PasswordEntry entry) {
        entries.remove(entry);
    }

    public PasswordEntry findById(String id) {
        for (PasswordEntry entry : entries) {
            if (entry.getId().equals(id)) {
                return entry;
            }
        }

        return null;
    }

    public List<PasswordEntry> findByService(String serviceName) {
        List<PasswordEntry> result = new ArrayList<>();

        for (PasswordEntry entry : entries) {
            if (entry.getServiceName().equalsIgnoreCase(serviceName)) {
                result.add(entry);
            }
        }

        return List.copyOf(result);
    }

    public List<PasswordEntry> getAllEntries() {
        return List.copyOf(entries);
    }

    @Override
    public Iterator<PasswordEntry> iterator() {
        return List.copyOf(entries).iterator();
    }
}
