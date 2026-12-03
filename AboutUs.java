import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AboutUs extends JFrame {
    JPanel panel;
    JLabel C1Label, C2Label, C3Label, C4Label, C5Label, C6Label, C7Label, C8Label, C9Label, C10Label, C11Label, C12Label, C13Label, C14Label, C15Label, C16Label, imgLabel;
    ImageIcon img;
    Color myColor;
    JButton backBtn;
    Font myFont, myFont1;

    public AboutUs() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        myColor = new Color(51, 204, 255);
        myFont = new Font("Times New Roman", Font.BOLD, 30);
        myFont1 = new Font("Cambria", Font.ITALIC, 16);

        panel = new JPanel();
        panel.setLayout(null);

        // Back Button
        backBtn = new JButton("Back");
        backBtn.setBounds(400, 450, 200, 40); // Adjusted position for better visibility
        backBtn.setFont(myFont1);
        panel.add(backBtn);

        // About Us Labels
        C1Label = new JLabel("About Us,");
        C1Label.setBounds(80, 50, 600, 40);
        C1Label.setFont(myFont);
        panel.add(C1Label);

        C2Label = new JLabel("At our Blood Bank, we are committed to making a life-saving difference through ");
        C2Label.setBounds(80, 100, 700, 40);
        C2Label.setFont(myFont1);
        panel.add(C2Label);

        C3Label = new JLabel("safe and reliable blood donation. Donating blood is not only a simple and quick");
        C3Label.setBounds(80, 120, 700, 40);
        C3Label.setFont(myFont1);
        panel.add(C3Label);

        C4Label = new JLabel("process, but it is also safe. Our procedures follow strict guidelines to ensure");
        C4Label.setBounds(80, 140, 700, 40);
        C4Label.setFont(myFont1);
        panel.add(C4Label);

        C5Label = new JLabel("that all equipment is sterile, and every donation is carefully monitored by ");
        C6Label = new JLabel("professionals. Blood donation is crucial because it helps those facing");
        C7Label = new JLabel("life-threatening conditions, surgeries, and emergencies. Your privacy and safety ");
        C8Label = new JLabel("are our top priorities, and we ensure that your personal information is handled ");
        C9Label = new JLabel("securely. By donating, you provide hope and save lives, because every donation makes");
        C10Label = new JLabel("an impact.");

        // Setting bounds and font for additional labels
        C5Label.setBounds(80, 160, 700, 40);
        C6Label.setBounds(80, 180, 700, 40);
        C7Label.setBounds(80, 200, 700, 40);
        C8Label.setBounds(80, 220, 700, 40);
        C9Label.setBounds(80, 240, 700, 40);
        C10Label.setBounds(80, 260, 700, 40);

        C5Label.setFont(myFont1);
        C6Label.setFont(myFont1);
        C7Label.setFont(myFont1);
        C8Label.setFont(myFont1);
        C9Label.setFont(myFont1);
        C10Label.setFont(myFont1);

        // Adding additional labels to the panel
        panel.add(C5Label);
        panel.add(C6Label);
        panel.add(C7Label);
        panel.add(C8Label);
        panel.add(C9Label);
        panel.add(C10Label);

        // Image Label
        img = new ImageIcon("jarif.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 550);
        panel.add(imgLabel);

        // Adding panel to frame
        this.add(panel);
        this.setVisible(true);

        // Action listener for the back button
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Login().setVisible(true); // Navigate back to Login frame
                dispose(); // Close AboutUs frame
            }
        });
    }


}
