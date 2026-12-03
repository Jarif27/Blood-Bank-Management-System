import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReceiverWelcome extends JFrame {
    JPanel panel;
    JLabel C2Label, C3Label, C4Label, C5Label, C6Label, C7Label, imgLabel;
    ImageIcon img;
    JButton backBtn, exitBtn; // Changed loginBtn to backBtn for clarity
    Color myColor;
    Font myFont, myFont1, myFont4;

    public ReceiverWelcome(String bloodNeed, String donationFrequency, String bloodType, String healthInsurance, String additionalNote) {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        myColor = new Color(51, 204, 255);
        myFont = new Font("Times New Roman", Font.BOLD, 30);
        myFont1 = new Font("Times New Roman", Font.ITALIC, 30);
        myFont4 = new Font("Cambria", Font.PLAIN, 20);

        panel = new JPanel();
        panel.setLayout(null);

        // Add information about the blood request
        C2Label = new JLabel("In this moment of need, your strength and");
        C2Label.setBounds(80, 100, 700, 40);
        C2Label.setFont(myFont1);
        panel.add(C2Label);

        C3Label = new JLabel("patience are invaluable.");
        C3Label.setBounds(80, 130, 700, 40);
        C3Label.setFont(myFont1);
        panel.add(C3Label);

        C4Label = new JLabel("We are dedicated to ensuring you receive");
        C4Label.setBounds(80, 160, 700, 40);
        C4Label.setFont(myFont1);
        panel.add(C4Label);

        C5Label = new JLabel("the blood you require as swiftly as possible.");
        C5Label.setBounds(80, 190, 700, 40);
        C5Label.setFont(myFont1);
        panel.add(C5Label);

        C6Label = new JLabel("Your health is our utmost priority, ");
        C6Label.setBounds(80, 220, 700, 40);
        C6Label.setFont(myFont1);
        panel.add(C6Label);

        C7Label = new JLabel("and we are here for you every step of the way.");
        C7Label.setBounds(80, 250, 700, 40);
        C7Label.setFont(myFont1);
        panel.add(C7Label);

        // Create back and exit buttons
        backBtn = new JButton("Back");
        backBtn.setBounds(220, 400, 100, 35);
        backBtn.setFont(myFont4);
        panel.add(backBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(350, 400, 100, 35);
        exitBtn.setFont(myFont4);
        panel.add(exitBtn);

        // Load background image
        img = new ImageIcon("jarif.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 600);
        panel.add(imgLabel);

        this.add(panel);

        // Action listeners for buttons
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new ReceiverInfo("", "", "", "", "", "", "", "", "").setVisible(true); // Navigate back to ReceiverInfo
                dispose(); // Close current frame
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Exit the application
            }
        });
    }


}
