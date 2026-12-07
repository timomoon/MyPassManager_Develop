package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class GuiWindow extends JFrame {
    private Storage storage;
    private FileManager fileManager;
    private PasswordManager manager;
    private String selectedFile;
    private boolean loaded;

    private DefaultListModel<String> filesModel;
    private JList<String> filesList;
    private JTextArea textArea;

    public GuiWindow() {
        storage = new Storage();
        fileManager = new FileManager();
        manager = new PasswordManager();
        loaded = false;

        setTitle("MyPassManager");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton chooseButton = new JButton("Выбрать файл");
        JButton connectButton = new JButton("Подключить файл");
        JButton loadButton = new JButton("Загрузить пароли");
        JButton saveButton = new JButton("Сохранить пароли");
        JButton editButton = new JButton("Изменить пароль");

        JPanel buttonsPanel = new JPanel();

        buttonsPanel.add(chooseButton);
        buttonsPanel.add(connectButton);
        buttonsPanel.add(loadButton);
        buttonsPanel.add(saveButton);
        buttonsPanel.add(editButton);

        filesModel = new DefaultListModel<>();
        filesList = new JList<>(filesModel);

        textArea = new JTextArea();
        textArea.setEditable(false);

        JPanel filesPanel = new JPanel(new BorderLayout());
        filesPanel.add(new JLabel("Подключённые файлы"), BorderLayout.NORTH);
        filesPanel.add(new JScrollPane(filesList), BorderLayout.CENTER);

        add(buttonsPanel, BorderLayout.NORTH);
        add(filesPanel, BorderLayout.WEST);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        chooseButton.addActionListener(e -> chooseFile());
        connectButton.addActionListener(e -> connectFile());
        loadButton.addActionListener(e -> loadFile());
        saveButton.addActionListener(e -> saveFile());


        filesList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedFile = filesList.getSelectedValue();
            }
        });
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            selectedFile = file.getAbsolutePath();

            JOptionPane.showMessageDialog(this, "Файл выбран");
        }
    }

    private void connectFile() {
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Сначала выберите файл");
            return;
        }

        if (storage.addFile(selectedFile)) {
            filesModel.addElement(selectedFile);
            JOptionPane.showMessageDialog(this, "Файл подключён");
        } else {
            JOptionPane.showMessageDialog(this, "Этот файл уже подключён");
        }
    }

    private void loadFile() {
        if (selectedFile == null || !storage.getFiles().contains(selectedFile)) {
            JOptionPane.showMessageDialog(this, "Сначала подключите файл");
            return;
        }

        try {
            manager = fileManager.load(selectedFile);
            loaded = true;

            StringBuilder result = new StringBuilder();

            for (PasswordEntry entry : manager) {
                result.append("Сервис: ").append(entry.getServiceName()).append("\n");
                result.append("Логин: ").append(entry.getUsername()).append("\n");
                result.append("Пароль: ").append(entry.getPassword()).append("\n");
                result.append("-------------------------\n");
            }

            textArea.setText(result.toString());

            if (result.isEmpty()) {
                textArea.setText("В файле нет паролей");
            }

        } catch (IOException | RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Не удалось загрузить файл");
        }
    }

    private void saveFile() {
        if (selectedFile == null || !loaded) {
            JOptionPane.showMessageDialog(this, "Сначала загрузите файл");
            return;
        }

        try {
            fileManager.save(manager, selectedFile);
            JOptionPane.showMessageDialog(this, "Данные сохранены");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Не удалось сохранить файл");
        }
    }

    public static void main(String[] args) {
        GuiWindow window = new GuiWindow();
        window.setVisible(true);
    }
}
