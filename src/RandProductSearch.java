import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Random;


public class RandProductSearch extends JFrame {
    private static final int RECORD_SIZE = 240;

    private JTextField searchTF = new JTextField(20);
    private JTextArea resultTA = new JTextArea(10,40);

    private RandomAccessFile raf;

    public RandProductSearch(){
        setTitle("Random Product Search");
        setSize(500,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        resultTA.setEditable(false);

        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> search());

        JPanel inputPnl = new JPanel();
        inputPnl.add(new JLabel("Partial Name:"));
        inputPnl.add(searchTF);
        inputPnl.add(searchBtn);

        add(inputPnl, BorderLayout.NORTH);
        add(new JScrollPane(resultTA), BorderLayout.CENTER);

        try{
            raf = new RandomAccessFile("src/ProductData.bin", "r");
        } catch (Exception e){
            JOptionPane.showMessageDialog(this, "File not found");
        }

        setVisible(true);
    }

    private void search(){
        resultTA.setText("");

        String searchKey = searchTF.getText().trim().toLowerCase();

        boolean found = false;

        try (RandomAccessFile raf = new RandomAccessFile("src/ProductData.bin", "r")) {
            for (int i = 0; i < raf.length() / RECORD_SIZE; i++) {
                if (readProductData(raf, i, searchKey)) {
                    found = true;
                }
            }
            if (!found){
                resultTA.append("No matching entries found");
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    private boolean readProductData(RandomAccessFile file, int record, String searchKey){
        try {
            file.seek(record * RECORD_SIZE);

            char[] nameChars = new char[35];
            for (int i = 0; i < 35; i++) {
                nameChars[i] = file.readChar();
            }
            String name = new String(nameChars).trim();

            char[] descChars = new char[75];
            for (int i = 0; i < 75; i++) {
                descChars[i] = file.readChar();
            }
            String desc = new String(descChars).trim();

            char[] idChars = new char[6];
            for (int i = 0; i < 6; i++) {
                idChars[i] = file.readChar();
            }
            String id = new String(idChars).trim();

            double cost = file.readDouble();

            if (name.toLowerCase().contains(searchTF.getText().trim().toLowerCase())) {
                resultTA.append(String.format("%s (%s) $%.2f\n%s\n\n", name, id, cost, desc));
                return true;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}
