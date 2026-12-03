import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReceiverInfo extends JFrame {

	JPanel panel;
	JLabel plaintextLabel, plaintextLabel1, bloodneedLabel, donationfrequencyLabel, typeofbloodneedLabel, healthinsuranceLabel, aditonalnoteLabel, imgLabel;
	JTextField userTF;
	JButton loginBtn, exitBtn;
	JRadioButton r1, r2, r3, r4;
	ButtonGroup bg1, bg2; // Added second button group for health insurance
	JComboBox<String> bloodNeedCombo, donationFrequencyCombo; // Changed to hold specific JComboBox variables
	ImageIcon img;
	Font myFont, myFont1, myFont3, myFont4;

	public ReceiverInfo(String name, String age, String gender, String contact, String email, String urgency, String bloodType, String quantity, String hospital) {
		super("Blood Bank");
		this.setBounds(270, 130, 1000, 550);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		myFont = new Font("Times New Roman", Font.ITALIC, 35);
		myFont1 = new Font("Cambria", Font.ITALIC, 20);
		myFont3 = new Font("Cambria", Font.BOLD, 24);
		myFont4 = new Font("Cambria", Font.PLAIN, 17);

		panel = new JPanel();
		panel.setLayout(null);

		plaintextLabel = new JLabel("The gift of blood is the gift of life");
		plaintextLabel.setBounds(250, 40, 600, 40);
		plaintextLabel.setFont(myFont);
		panel.add(plaintextLabel);

		plaintextLabel1 = new JLabel("More Information:");
		plaintextLabel1.setBounds(90, 105, 600, 40);
		plaintextLabel1.setFont(myFont3);
		panel.add(plaintextLabel1);

		bloodneedLabel = new JLabel("Reason For Blood Need:");
		bloodneedLabel.setBounds(90, 150, 400, 30);
		bloodneedLabel.setFont(myFont1);
		panel.add(bloodneedLabel);

		String[] bloodNeedItems = {"Surgery", "Accident", "Cancer Treatment", "Anemia", "Pregnancy Treatment", "Dengue Fever"};
		bloodNeedCombo = new JComboBox<>(bloodNeedItems);
		bloodNeedCombo.setBounds(370, 150, 200, 30);
		panel.add(bloodNeedCombo);

		donationfrequencyLabel = new JLabel("Donation Frequency:");
		donationfrequencyLabel.setBounds(90, 190, 400, 30);
		donationfrequencyLabel.setFont(myFont1);
		panel.add(donationfrequencyLabel);

		r1 = new JRadioButton("One Time Donation");
		r1.setBounds(370, 190, 150, 30);
		panel.add(r1);

		r2 = new JRadioButton("Multiple Donation");
		r2.setBounds(550, 190, 150, 30);
		panel.add(r2);

		bg1 = new ButtonGroup();
		bg1.add(r1);
		bg1.add(r2);

		typeofbloodneedLabel = new JLabel("Type of Blood Need:");
		typeofbloodneedLabel.setBounds(90, 230, 400, 30);
		typeofbloodneedLabel.setFont(myFont1);
		panel.add(typeofbloodneedLabel);

		String[] bloodTypeItems = {"Plasma", "Platelet", "RBC", "WBC"};
		JComboBox<String> bloodTypeCombo = new JComboBox<>(bloodTypeItems);
		bloodTypeCombo.setBounds(370, 230, 200, 30);
		panel.add(bloodTypeCombo);

		healthinsuranceLabel = new JLabel("Health Insurance:");
		healthinsuranceLabel.setBounds(90, 270, 400, 30);
		healthinsuranceLabel.setFont(myFont1);
		panel.add(healthinsuranceLabel);

		r3 = new JRadioButton("YES");
		r3.setBounds(370, 275, 100, 20);
		panel.add(r3);

		r4 = new JRadioButton("NO");
		r4.setBounds(520, 275, 100, 20);
		panel.add(r4);

		bg2 = new ButtonGroup(); // Separate button group for health insurance
		bg2.add(r3);
		bg2.add(r4);

		aditonalnoteLabel = new JLabel("Additional Note:");
		aditonalnoteLabel.setBounds(90, 310, 400, 30);
		aditonalnoteLabel.setFont(myFont1);
		panel.add(aditonalnoteLabel);

		userTF = new JTextField();
		userTF.setBounds(370, 310, 200, 70);
		panel.add(userTF);

		loginBtn = new JButton("Submit");
		loginBtn.setBounds(250, 420, 110, 40);
		loginBtn.setFont(myFont4);
		panel.add(loginBtn);

		exitBtn = new JButton("Back");
		exitBtn.setBounds(530, 420, 100, 40);
		exitBtn.setFont(myFont4);
		panel.add(exitBtn);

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
		loginBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Collect data from fields if needed
				String bloodNeed = (String) bloodNeedCombo.getSelectedItem();
				String donationFrequency = r1.isSelected() ? "One Time Donation" : "Multiple Donation";
				String bloodType = (String) bloodTypeCombo.getSelectedItem();
				String healthInsurance = r3.isSelected() ? "YES" : "NO";
				String additionalNote = userTF.getText();

				// Create a new ReceiverWelcome frame
				ReceiverWelcome receiverWelcome = new ReceiverWelcome(bloodNeed, donationFrequency, bloodType, healthInsurance, additionalNote);
				receiverWelcome.setVisible(true);
				dispose(); // Close the current frame
			}
		});

		exitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Receiver().setVisible(true); // Go back to Receiver
				dispose(); // Close the current frame
			}
		});
	}


}
