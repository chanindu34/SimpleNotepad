import javax.swing.*;
import java.awt.*;
import java.io.*;
public class SimpleNotepad extends JFrame{
    private JTextArea textArea;
    private JFileChooser fileChooser;
    public SimpleNotepad(){
        setTitle("Simple Notepad");
        setSize(600,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize the file chooser
        fileChooser = new JFileChooser();

        //Add text area
        textArea = new JTextArea();
        add(new JScrollPane(textArea),BorderLayout.CENTER);
        //Create Menu Bar
        JMenuBar menuBar = new JMenuBar();
        //File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem =new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");
        //Add functionality
        newItem.addActionListener(e -> textArea.setText(""));
        openItem.addActionListener(e -> openFile());
        saveItem.addActionListener(e -> saveFile());
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        //Edit Menu
        JMenu editMenu = new JMenu("Edit");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");
        JMenuItem selectAllItem = new JMenuItem("Select All");
        //Add edit functionality
        cutItem.addActionListener(e -> textArea.cut());
        copyItem.addActionListener(e -> textArea.copy());
        pasteItem.addActionListener(e -> textArea.paste());
        selectAllItem.addActionListener(e -> textArea.selectAll());
        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.addSeparator();
        editMenu.add(selectAllItem);
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        setJMenuBar(menuBar);
    }
    private void openFile(){
        int option = fileChooser.showOpenDialog(this);
        if (option==JFileChooser.APPROVE_OPTION){
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))){
                textArea.read(reader,null);
            }catch (IOException ex) {
                JOptionPane.showMessageDialog(this,"Error Opening File: " + ex.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    private void saveFile(){
        int option = fileChooser.showSaveDialog(this);
        if (option== JFileChooser.APPROVE_OPTION){
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                textArea.write(writer);
                JOptionPane.showMessageDialog(this,"File Saved Successfully","Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,"Error Saving File: " + ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    public static void main(String[] args){
        new SimpleNotepad().setVisible(true);
    }
}