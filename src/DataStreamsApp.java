import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.util.stream.*;

public class DataStreamsApp extends JFrame {
    private JTextArea leftArea, rightArea;
    private JTextField searchField;
    private JButton loadButton, searchButton, quitButton;
    private File textFile;

    public DataStreamsApp() {
        setTitle("Java Data Streams");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        searchField = new JTextField(20);
        loadButton = new JButton("Load File");
        searchButton = new JButton("Search");
        quitButton = new JButton("Quit");
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(loadButton);
        topPanel.add(searchButton);
        topPanel.add(quitButton);
        add(topPanel, BorderLayout.NORTH);

        leftArea = new JTextArea();
        rightArea = new JTextArea();
        leftArea.setEditable(false);
        rightArea.setEditable(false);
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(leftArea), new JScrollPane(rightArea));
        splitPane.setDividerLocation(400);
        add(splitPane, BorderLayout.CENTER);

        loadButton.addActionListener(e -> loadFile());
        searchButton.addActionListener(e -> searchFile());
        quitButton.addActionListener(e -> System.exit(0));
    }

    private void loadFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            textFile = chooser.getSelectedFile();
            leftArea.setText("");
            try (Stream<String> lines = Files.lines(textFile.toPath())) {
                lines.forEach(line -> leftArea.append(line + "\n"));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error loading file");
            }
        }
    }

    private void searchFile() {
        if (textFile == null) {
            JOptionPane.showMessageDialog(this, "Load a file first");
            return;
        }
        String query = searchField.getText().trim().toLowerCase();
        rightArea.setText("");
        try (Stream<String> lines = Files.lines(textFile.toPath())) {
            lines.filter(line -> line.toLowerCase().contains(query))
                    .forEach(line -> rightArea.append(line + "\n"));
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DataStreamsApp().setVisible(true));
    }
}