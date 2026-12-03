import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DonorInfo extends JFrame {
	JPanel panel;
	JLabel plaintextLabel, plaintextLabel1, donataionMLabel, preferableDcenterLabel, typeofDonation, abailabilityLabel, imgLabel, dpneorGroupLabel, motivationLabel;
	JTextField userTF1, userTF2;
	JButton loginBtn, exitBtn;
	JComboBox<String> combo;  // Specify the type of JComboBox
	ImageIcon img;
	Font myFont, myFont1, myFont3, myFont4;

	public DonorInfo() {
		super("Blood Bank");
		this.setBounds(270, 130, 1000, 550);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		myFont = new Font("Times New Roman", Font.ITALIC, 35);
		myFont1 = new Font("Cambria", Font.ITALIC, 20);
		myFont3 = new Font("Cambria", Font.BOLD, 24);
		myFont4 = new Font("Cambria", Font.PLAIN, 17);

		panel = new JPanel();
		panel.setLayout(null);

		// UI Components
		plaintextLabel = new JLabel("The gift of blood is the gift of life");
		plaintextLabel.setBounds(250, 40, 600, 40);
		plaintextLabel.setFont(myFont);
		panel.add(plaintextLabel);

		plaintextLabel1 = new JLabel("More Information:");
		plaintextLabel1.setBounds(90, 105, 600, 40);
		plaintextLabel1.setFont(myFont3);
		panel.add(plaintextLabel1);

		donataionMLabel = new JLabel("Last Donation Month:");
		donataionMLabel.setBounds(90, 150, 400, 30);
		donataionMLabel.setFont(myFont1);
		panel.add(donataionMLabel);

		String items[] = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		combo = new JComboBox<>(items);
		combo.setBounds(370, 150, 200, 30);
		panel.add(combo);

		preferableDcenterLabel = new JLabel("Preferable Donation Area:");
		preferableDcenterLabel.setBounds(90, 190, 400, 30);
		preferableDcenterLabel.setFont(myFont1);
		panel.add(preferableDcenterLabel);

		String items1[] = {"Shahbag", "Dhanmondi", "Mohammadpur", "Bara Moghbazar", "Mirpur", "Uttara", "Gulshan", "Banani", "Motijheel", "Rajarbagh", "Cantonment", "Farmgate"};
		combo = new JComboBox<>(items1);
		combo.setBounds(370, 190, 200, 30);
		panel.add(combo);

		typeofDonation = new JLabel("Type of Donation Blood:");
		typeofDonation.setBounds(90, 230, 400, 30);
		typeofDonation.setFont(myFont1);
		panel.add(typeofDonation);

		String items2[] = {"Platelet", "WBC", "RBC"};
		combo = new JComboBox<>(items2);
		combo.setBounds(370, 230, 200, 30);
		panel.add(combo);

		abailabilityLabel = new JLabel("Availability:");
		abailabilityLabel.setBounds(90, 270, 400, 30);
		abailabilityLabel.setFont(myFont1);
		panel.add(abailabilityLabel);

		String items3[] = {"Morning", "Day", "Night"};
		combo = new JComboBox<>(items3);
		combo.setBounds(370, 270, 200, 30);
		panel.add(combo);

		dpneorGroupLabel = new JLabel("Donor Group:");
		dpneorGroupLabel.setBounds(90, 310, 400, 30);
		dpneorGroupLabel.setFont(myFont1);
		panel.add(dpneorGroupLabel);

		userTF1 = new JTextField();
		userTF1.setBounds(370, 310, 200, 30);
		panel.add(userTF1);

		motivationLabel = new JLabel("Motivation:");
		motivationLabel.setBounds(90, 350, 400, 30);
		motivationLabel.setFont(myFont1);
		panel.add(motivationLabel);

		userTF2 = new JTextField();
		userTF2.setBounds(370, 350, 200, 90);
		panel.add(userTF2);

		// Buttons
		loginBtn = new JButton("Submit");
		loginBtn.setBounds(250, 450, 110, 40);
		loginBtn.setFont(myFont4);
		panel.add(loginBtn);

		exitBtn = new JButton("Back");
		exitBtn.setBounds(530, 450, 100, 40);
		exitBtn.setFont(myFont4);
		panel.add(exitBtn);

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
		loginBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Open the DonorWelcome screen
				new DonorWelcome().setVisible(true); // Ensure this class exists
				dispose(); // Close the current frame
			}
		});

		exitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Return to the Donor screen
				new Donor().setVisible(true); // Ensure this class exists
				dispose(); // Close the current frame
			}
		});
	}


}
