import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Receiver extends JFrame {

    JPanel panel;
    JLabel plaintextLabel, plaintextLabel1, nameLabel, ageLabel, genderLabel, contactLabel, emailLabel, urgencyLabel, bloodtypeLabel, quantityLabel, hospitalLabel, imgLabel;
    JTextField nameTF, ageTF, contactTF, emailTF, hospitalTF;
    JButton submitBtn, backBtn;
    JRadioButton r1, r2;
    ButtonGroup bg1;
    JComboBox<String> urgencyCombo, bloodTypeCombo, quantityCombo;
    ImageIcon img;
    Color myColor;
    Font myFont, myFont1, myFont3;

    public Receiver() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        myColor = new Color(51, 204, 255);
        myFont = new Font("Times New Roman", Font.ITALIC, 30);
        myFont1 = new Font("Cambria", Font.ITALIC, 20);
        myFont3 = new Font("Cambria", Font.BOLD, 17);

        panel = new JPanel();
        panel.setLayout(null);

        plaintextLabel = new JLabel("*The gift of blood is the gift of life*");
        plaintextLabel.setBounds(300, 20, 600, 40);
        plaintextLabel.setFont(myFont);
        panel.add(plaintextLabel);

        plaintextLabel1 = new JLabel("Receiver Information :");
        plaintextLabel1.setBounds(250, 100, 400, 30);
        plaintextLabel1.setFont(myFont3);
        panel.add(plaintextLabel1);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(250, 150, 200, 30);
        nameLabel.setFont(myFont1);
        panel.add(nameLabel);

        nameTF = new JTextField();
        nameTF.setBounds(460, 153, 200, 25);
        panel.add(nameTF);

        ageLabel = new JLabel("Age:");
        ageLabel.setBounds(250, 180, 200, 30);
        ageLabel.setFont(myFont1);
        panel.add(ageLabel);

        ageTF = new JTextField();
        ageTF.setBounds(460, 183, 100, 25);
        panel.add(ageTF);

        genderLabel = new JLabel("Gender:");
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

        contactLabel = new JLabel("Contact Number:");
        contactLabel.setBounds(250, 240, 200, 30);
        contactLabel.setFont(myFont1);
        panel.add(contactLabel);

        contactTF = new JTextField();
        contactTF.setBounds(460, 243, 200, 25);
        panel.add(contactTF);

        emailLabel = new JLabel("E-mail:");
        emailLabel.setBounds(250, 270, 200, 30);
        emailLabel.setFont(myFont1);
        panel.add(emailLabel);

        emailTF = new JTextField();
        emailTF.setBounds(460, 273, 200, 25);
        panel.add(emailTF);

        urgencyLabel = new JLabel("Urgency:");
        urgencyLabel.setBounds(250, 300, 200, 30);
        urgencyLabel.setFont(myFont1);
        panel.add(urgencyLabel);

        String[] urgencyItems = {"3 hr", "6 hr", "12 hr", "24 hr"};
        urgencyCombo = new JComboBox<>(urgencyItems);
        urgencyCombo.setBounds(460, 305, 100, 25);
        panel.add(urgencyCombo);

        bloodtypeLabel = new JLabel("Blood Type:");
        bloodtypeLabel.setBounds(250, 340, 200, 30);
        bloodtypeLabel.setFont(myFont1);
        panel.add(bloodtypeLabel);

        String[] bloodTypeItems = {"A+", "A-", "AB+", "AB-", "O+", "O-", "B+", "B-"};
        bloodTypeCombo = new JComboBox<>(bloodTypeItems);
        bloodTypeCombo.setBounds(460, 343, 100, 25);
        panel.add(bloodTypeCombo);

        quantityLabel = new JLabel("Quantity of Blood:");
        quantityLabel.setBounds(250, 370, 200, 30);
        quantityLabel.setFont(myFont1);
        panel.add(quantityLabel);

        String[] quantityItems = {"1 Bag", "2 Bag", "3 Bag"};
        quantityCombo = new JComboBox<>(quantityItems);
        quantityCombo.setBounds(460, 373, 100, 25);
        panel.add(quantityCombo);

        hospitalLabel = new JLabel("Hospital Name:");
        hospitalLabel.setBounds(250, 400, 200, 30);
        hospitalLabel.setFont(myFont1);
        panel.add(hospitalLabel);

        hospitalTF = new JTextField();
        hospitalTF.setBounds(460, 403, 200, 25);
        panel.add(hospitalTF);

        submitBtn = new JButton("NEXT");
        submitBtn.setBounds(330, 450, 100, 30);
        submitBtn.setFont(myFont3);
        panel.add(submitBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(600, 450, 100, 30);
        backBtn.setFont(myFont3);
        panel.add(backBtn);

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
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Collect data entered by the user
                String name = nameTF.getText();
                String age = ageTF.getText();
                String gender = r1.isSelected() ? "Male" : "Female";
                String contact = contactTF.getText();
                String email = emailTF.getText();
                String urgency = (String) urgencyCombo.getSelectedItem();
                String bloodType = (String) bloodTypeCombo.getSelectedItem();
                String quantity = (String) quantityCombo.getSelectedItem();
                String hospital = hospitalTF.getText();

                // Create a new ReceiverInfo frame and pass the information
                ReceiverInfo receiverInfo = new ReceiverInfo(name, age, gender, contact, email, urgency, bloodType, quantity, hospital);
                receiverInfo.setVisible(true);
                dispose(); // Close the current frame
            }
        });

        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new DonorReceiver().setVisible(true); // Go back to DonorReceiver
                dispose(); // Close the current frame
            }
        });
    }


}
