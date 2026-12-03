import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DonorWelcome extends JFrame {
    JPanel panel;
    JLabel C2Label, C3Label, C4Label, C5Label, C6Label, imgLabel;
    ImageIcon img;
    JButton backBtn, exitBtn;
    Color myColor;
    Font myFont, myFont1, myFont4;

    public DonorWelcome() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        myColor = new Color(51, 204, 255);
        myFont = new Font("Times New Roman", Font.BOLD, 30);
        myFont1 = new Font("Times New Roman", Font.ITALIC, 30);
        myFont4 = new Font("Cambria", Font.PLAIN, 20);

        panel = new JPanel();
        panel.setLayout(null);

        // Welcome Messages
        C2Label = new JLabel("A single pint of blood can save lives, ");
        C2Label.setBounds(80, 100, 700, 40);
        C2Label.setFont(myFont1);
        panel.add(C2Label);

        C3Label = new JLabel("and today, you are that hero.");
        C3Label.setBounds(80, 130, 700, 40);
        C3Label.setFont(myFont1);
        panel.add(C3Label);

        C4Label = new JLabel("Thank you for your compassion");
        C4Label.setBounds(80, 160, 700, 40);
        C4Label.setFont(myFont1);
        panel.add(C4Label);

        C5Label = new JLabel("courage, and generosity. Your gift is priceless,");
        C6Label = new JLabel("and the lives you touch will forever be grateful.");
        C5Label.setBounds(80, 190, 700, 40);
        C6Label.setBounds(80, 220, 700, 40);
        C5Label.setFont(myFont1);
        C6Label.setFont(myFont1);
        panel.add(C5Label);
        panel.add(C6Label);

        // Buttons
        backBtn = new JButton("Back");
        backBtn.setBounds(220, 400, 100, 35);
        backBtn.setFont(myFont4);
        panel.add(backBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(350, 400, 100, 35);
        exitBtn.setFont(myFont4);
        panel.add(exitBtn);

        // Image
        img = new ImageIcon("jarif.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 600);
        panel.add(imgLabel);

        this.add(panel);
        this.setVisible(true);

        // Action listeners for buttons
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Return to the DonorInfo screen
                new DonorInfo().setVisible(true); // Ensure this class exists
                dispose(); // Close the current frame
            }
        });

        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Exit the application
                System.exit(0);
            }
        });
    }


}
