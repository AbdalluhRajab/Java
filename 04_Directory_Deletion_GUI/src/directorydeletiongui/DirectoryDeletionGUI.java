import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;

class DirectoryDeletionGUI extends JFrame implements ActionListener {

    private JPanel northPanel, southPanel;
    private JButton btnSelect, btnDelete;
    private JTextField tfPath;
    private JTextArea taStatus;
    private JScrollPane scrollPane;

    private File selectedDir;

    public DirectoryDeletionGUI() {
        super("Directory Deleter");

        northPanel = new JPanel();
        southPanel = new JPanel();

        northPanel.setLayout(new BorderLayout(5, 5));
        southPanel.setLayout(new FlowLayout());

        tfPath = new JTextField(30);
        tfPath.setEditable(false);
        northPanel.add(new JLabel("Selected Directory: "), BorderLayout.WEST);
        northPanel.add(tfPath, BorderLayout.CENTER);

        btnSelect = new JButton("Select Directory");
        btnDelete = new JButton("Delete Directory");
        btnDelete.setEnabled(false);
        southPanel.add(btnSelect);
        southPanel.add(btnDelete);

        taStatus = new JTextArea(10, 40);
        taStatus.setEditable(false);
        taStatus.setLineWrap(true);
        taStatus.setWrapStyleWord(true);

        scrollPane = new JScrollPane(taStatus);

        add(northPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        btnSelect.addActionListener(this);
        btnDelete.addActionListener(this);

        setSize(520, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == btnSelect) {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int res = chooser.showOpenDialog(this);

            if (res == JFileChooser.APPROVE_OPTION) {
                selectedDir = chooser.getSelectedFile();
                tfPath.setText(selectedDir.getAbsolutePath());
                taStatus.setText("Selected: " + selectedDir.getAbsolutePath() + "\n");
                btnDelete.setEnabled(true);
            }
        } else if (source == btnDelete) {
            if (selectedDir == null || !selectedDir.exists()) {
                JOptionPane.showMessageDialog(this, "Please select a valid directory to delete", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            File[] files = selectedDir.listFiles();
            if (files == null || files.length == 0) {
                JOptionPane.showMessageDialog(this,
                        "The selected directory is empty. Please select a non-empty directory.",
                        "Empty Directory", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this directory and all its contents?\n" + selectedDir.getAbsolutePath(),
                    "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                taStatus.append("Starting deletion...\n");
                btnDelete.setEnabled(false);
                btnSelect.setEnabled(false);

                new Thread(() -> {
                    long deletedCount = deleteRecursive(selectedDir);
                    SwingUtilities.invokeLater(() -> {
                        taStatus.append("Deleted " + deletedCount + " files/folders.\n");
                        tfPath.setText("");
                        btnDelete.setEnabled(false);
                        btnSelect.setEnabled(true);
                        selectedDir = null;
                    });
                }).start();
            }
        }
    }

    private long deleteRecursive(File file) {
        long count = 0;
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File f : children) {
                    count += deleteRecursive(f);
                }
            }
        }

        if (file.delete()) {
            count++;
            String path = file.getAbsolutePath();
            SwingUtilities.invokeLater(() -> taStatus.append("Deleted: " + path + "\n"));
        } else {
            String path = file.getAbsolutePath();
            SwingUtilities.invokeLater(() -> taStatus.append("Failed to delete: " + path + "\n"));
        }
        return count;
    }

    public static void main(String[] args) {
        new DirectoryDeletionGUI();
    }
}
