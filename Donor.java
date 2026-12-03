import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Donor extends JFrame {
    JPanel panel;
    JLabel plaintextLabel, plaintextLabel1, nameLabel, ageLabel, genderLabel, contactLabel, emailLabel, emergencycontactLabel, bloodtypeLabel, imgLabel;
    JTextField nameTF, ageTF, contactTF, emailTF, emergencyTF;
    JButton nextBtn, backBtn;
    JRadioButton r1, r2;
    ButtonGroup bg1;
    JComboBox<String> bloodTypeCombo;
    ImageIcon img;
    Font myFont, myFont1, myFont3;

    public Donor() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFont = new Font("Times New Roman", Font.ITALIC, 30);
        myFont1 = new Font("Cambria", Font.ITALIC, 20);
        myFont3 = new Font("Cambria", Font.BOLD, 17);

        panel = new JPanel();
        panel.setLayout(null);

        // Labels and Text Fields
        plaintextLabel = new JLabel("*The gift of blood is the gift of life*");
        plaintextLabel.setBounds(300, 20, 600, 40);
        plaintextLabel.setFont(myFont);
        panel.add(plaintextLabel);

        plaintextLabel1 = new JLabel("Donor Information :");
        plaintextLabel1.setBounds(250, 100, 400, 30);
        plaintextLabel1.setFont(myFont3);
        panel.add(plaintextLabel1);

        nameLabel = new JLabel("Name :");
        nameLabel.setBounds(250, 150, 200, 30);
        nameLabel.setFont(myFont1);
        panel.add(nameLabel);

        nameTF = new JTextField();
        nameTF.setBounds(460, 153, 200, 25);
        panel.add(nameTF);

        ageLabel = new JLabel("Age :");
        ageLabel.setBounds(250, 180, 200, 30);
        ageLabel.setFont(myFont1);
        panel.add(ageLabel);

        ageTF = new JTextField();
        ageTF.setBounds(460, 183, 100, 25);
        panel.add(ageTF);

        genderLabel = new JLabel("Gender :");
        genderLabel.setBounds(250, 210, 200, 30);
        genderLabel.setFont(myFont1);
        panel.add(genderLabel);

        r1 = new JRadioButton("Male");
        r1.setBounds(460, 213, 100, 25);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(580, 213, 100, 25);
        panel.add(r2);

        bg1 = new ButtonGroup();
        bg1.add(r1);
        bg1.add(r2);

        contactLabel = new JLabel("Contact Number :");
        contactLabel.setBounds(250, 240, 200, 30);
        contactLabel.setFont(myFont1);
        panel.add(contactLabel);

        contactTF = new JTextField();
        contactTF.setBounds(460, 243, 200, 25);
        panel.add(contactTF);

        emailLabel = new JLabel("E-mail :");
        emailLabel.setBounds(250, 270, 200, 30);
        emailLabel.setFont(myFont1);
        panel.add(emailLabel);

        emailTF = new JTextField();
        emailTF.setBounds(460, 273, 200, 25);
        panel.add(emailTF);

        emergencycontactLabel = new JLabel("Emergency Contact :");
        emergencycontactLabel.setBounds(250, 300, 200, 30);
        emergencycontactLabel.setFont(myFont1);
        panel.add(emergencycontactLabel);

        emergencyTF = new JTextField();
        emergencyTF.setBounds(460, 305, 200, 25);
        panel.add(emergencyTF);

        bloodtypeLabel = new JLabel("Blood Type :");
        bloodtypeLabel.setBounds(250, 340, 200, 30);
        bloodtypeLabel.setFont(myFont1);
        panel.add(bloodtypeLabel);

        String[] bloodTypes = {"A+", "A-", "AB+", "AB-", "O+", "O-", "B+", "B-"};
        bloodTypeCombo = new JComboBox<>(bloodTypes);
        bloodTypeCombo.setBounds(460, 343, 100, 25);
        panel.add(bloodTypeCombo);

        // Buttons
        nextBtn = new JButton("NEXT");
        nextBtn.setBounds(290, 420, 100, 30);
        nextBtn.setFont(myFont3);
        panel.add(nextBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(560, 420, 100, 30);
        backBtn.setFont(myFont3);
        panel.add(backBtn);

        // Images
        img = new ImageIcon("rk.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(10, 10, 100, 100);
        panel.add(imgLabel);

        img = new ImageIcon("jarif.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 600);
        panel.add(imgLabel);

        this.add(panel);
        this.setVisible(true);

        // Action listeners for buttons
        nextBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DonorInfo().setVisible(true); // Adjust as necessary
                dispose(); // Close current frame
            }
        });

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Navigate back to the previous screen (e.g., welcome screen)
                new DonorReceiver().setVisible(true); // Adjust as necessary
                dispose(); // Close current frame
            }
        });
    }


}
