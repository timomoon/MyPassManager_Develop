package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.Iterator;
import java.util.List;

public class PasswordManagerCheck {

    public static void main(String[] args) {
        PasswordManager manager = new PasswordManager();

        PasswordEntry google1 = new PasswordEntry(
                "Google", "user1@gmail.com", "pass1"
        );

        PasswordEntry google2 = new PasswordEntry(
                "Google", "user2@gmail.com", "pass2"
        );

        manager.addEntry(google1);
        manager.addEntry(google2);

        System.out.println("id первой записи: " + google1.getId());
        System.out.println("id второй записи: " + google2.getId());

        System.out.println("колво записей: "
                + manager.getAllEntries().size());

        PasswordEntry foundById = manager.findById(google2.getId());

        if (foundById != null) {
            System.out.println("Найден аккаунт по id: "
                    + foundById.getUsername());
        } else {
            System.out.println("запись с таким id не найдена");
        }

        List<PasswordEntry> foundByService =
                manager.findByService("Google");

        System.out.println("все найденные аккаунты google:");

        for (PasswordEntry entry : foundByService) {
            System.out.println(entry.getUsername());
        }
        System.out.println("перебор через iterable ");

        for (PasswordEntry entry : manager) {
            System.out.println(entry.getServiceName()
                    + "-" + entry.getUsername());
        }

        CoderDecoder coder = new CoderDecoder();

        String original = "checkEncode";
        String encrypted = coder.encrypt(original);
        String decrypted = coder.decrypt(encrypted);

        System.out.println("исходный: " + original);
        System.out.println("зашифрованный: " + encrypted);
        System.out.println("расшифрованный: " + decrypted);

        FileManager fileManager = new FileManager();

        try {
            fileManager.save(manager, "passwords.json");
            System.out.println("Файл сохранён");

            PasswordManager loadedManager = fileManager.load("passwords.json");
            System.out.println("Файл загружен");

            for (PasswordEntry entry : loadedManager) {
                System.out.println(entry.getServiceName() + " - " + entry.getUsername());
            }

            System.out.println("проверка ID:");

            System.out.println(
                    manager.getAllEntries().get(0).getId()
                            .equals(loadedManager.getAllEntries().get(0).getId())
            );

            System.out.println(
                    manager.getAllEntries().get(1).getId()
                            .equals(loadedManager.getAllEntries().get(1).getId())
            );

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }



        Storage storage = new Storage();
        System.out.println("Первое добавление файла: " + storage.addFile("passwords.json"));
        System.out.println("Добавление того же файла: " + storage.addFile("passwords.json"));

        storage.addFile("passwords.json");
        storage.addFile("backup.json");
        storage.addFile("work.json");

        System.out.println(storage.getFileWithIndex(0));
        System.out.println(storage.getFileWithIndex(1));
        System.out.println(storage.getFileWithIndex(2));
        System.out.println(storage.getFileWithIndex(3));
        System.out.println(storage.getFileWithName("backup.json"));
        System.out.println(storage.getFileWithName("other.json"));

        for (String file : storage) {
            System.out.println(file);
        }

        for (String file : storage.getFiles()) {
            System.out.println(file);
        }

        /* manager.getAllEntries().clear();
        Iterator<PasswordEntry> iterator = manager.iterator();

        iterator.next();
        iterator.remove(); */

    }
}

