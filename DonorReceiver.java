import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DonorReceiver extends JFrame {
    JPanel panel;
    JLabel plaintextLabel, imgLabel;
    JButton AsaDonorBtn, AsaReceiverBtn, BackBtn;
    ImageIcon img;
    Font myFont;

    public DonorReceiver() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the font for the buttons and labels
        myFont = new Font("Cambria", Font.BOLD, 20);

        // Initialize the panel and set layout
        panel = new JPanel();
        panel.setLayout(null); // Use absolute positioning

        // Add a label for the message
        plaintextLabel = new JLabel("The gift of blood is the gift of life");
        plaintextLabel.setBounds(300, 20, 600, 40);
        plaintextLabel.setFont(myFont);
        panel.add(plaintextLabel);

        // Create and add the buttons
        AsaDonorBtn = new JButton("As A Donor");
        AsaDonorBtn.setBounds(250, 200, 200, 40);
        AsaDonorBtn.setFont(myFont);
        panel.add(AsaDonorBtn);

        AsaReceiverBtn = new JButton("As A Receiver");
        AsaReceiverBtn.setBounds(580, 200, 200, 40);
        AsaReceiverBtn.setFont(myFont);
        panel.add(AsaReceiverBtn);

        BackBtn = new JButton("Back");
        BackBtn.setBounds(470, 300, 80, 40);
        BackBtn.setFont(myFont);
        panel.add(BackBtn);

        // Set the background image
        img = new ImageIcon("jarif.jpg"); // Ensure this image exists in your project folder
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 600);
        panel.add(imgLabel);

        // Ensure that the buttons and labels are on top of the background image


        // Action listeners for buttons
        AsaDonorBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Donor(); // Open donor frame
                dispose(); // Close current frame
            }
        });

        AsaReceiverBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Receiver(); // Open receiver frame
                dispose(); // Close current frame
            }
        });

        BackBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close signup frame
                new Login().setVisible(true); // Open login frame
            }
        });

        // Add the panel to the frame
        this.add(panel);
        this.setVisible(true); // Make the frame visible
    }


}
