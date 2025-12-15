import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

public class RandProductMaker extends JFrame {
    private JTextField idTF;
    private JTextField nameTF;
    private JTextField descriptionTF;
    private JTextField costTF;
    private JTextField recordCountTF;

    private int recordCount = 0;

    private static final int RECORD_SIZE = 240;

   public RandProductMaker(){
       setTitle("Random Product Maker");
       setSize(600,600);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLayout(new GridLayout(6,2));

       idTF = new JTextField();
       nameTF = new JTextField();
       descriptionTF = new JTextField();
       costTF = new JTextField();
       recordCountTF = new JTextField("0");

       recordCountTF.setEditable(false);

       add(new JLabel("ID:"));
       add(idTF);
       add(new JLabel("Name:"));
       add(nameTF);
       add(new JLabel("Description:"));
       add(descriptionTF);
       add(new JLabel("Cost:"));
       add(costTF);
       add(new JLabel("Record Count:"));
       add(recordCountTF);

       JButton addBtn = new JButton("Add");
       JButton quitBtn = new JButton("Quit");

       addBtn.addActionListener((ActionEvent e) -> addEntry());
       quitBtn.addActionListener((ActionEvent e) -> System.exit(0));

       add(addBtn);
       add(quitBtn);

       try (RandomAccessFile raf = new RandomAccessFile("src/ProductData.bin", "rw")) {
           recordCount = (int) (raf.length() / RECORD_SIZE);
           recordCountTF.setText(String.valueOf(recordCount));
       } catch (IOException e) {
           recordCountTF.setText("0");
       }

       setVisible(true);
   }

   private void addEntry(){
       if (idTF.getText().trim().isEmpty() || nameTF.getText().trim().isEmpty() || descriptionTF.getText().trim().isEmpty() || costTF.getText().trim().isEmpty()) {
           JOptionPane.showMessageDialog(this, "All fields are required");
           return;
       }

       String id = idTF.getText().trim();
       String name = nameTF.getText().trim();
       String description = descriptionTF.getText().trim();
       double cost = Double.parseDouble(costTF.getText().trim());

       recordData(recordCount, name, description, id, cost);
       recordCount++;
       recordCountTF.setText(String.valueOf(recordCount));

       idTF.setText("");
       nameTF.setText("");
       descriptionTF.setText("");
       costTF.setText("");

       JOptionPane.showMessageDialog(this, "Product added");
   }

   private void recordData(int recordCount, String name, String description, String id, double cost){
       try (RandomAccessFile raf = new RandomAccessFile("src/ProductData.bin", "rw")){
           raf.seek(raf.length());
           raf.writeChars(String.format("%-35s", name));
           raf.writeChars(String.format("%-75s", description));
           raf.writeChars(String.format("%-6s", id));
           raf.writeDouble(cost);
       } catch(IOException e){
           e.printStackTrace();
       }

   }

}
