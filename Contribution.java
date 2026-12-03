import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Contribution extends JFrame {
	JPanel panel;
	JLabel C1Label, C2Label, C3Label, C4Label, C5Label, imgLabel;
	ImageIcon img;
	Color myColor;
	Font myFont, myFont1, myFont2, myFont3;
	JButton backBtn; // Declare back button

	public Contribution() {
		super("Blood Bank");
		this.setBounds(420, 90, 500, 500);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		myColor = new Color(51, 204, 255);
		myFont = new Font("Cambria", Font.BOLD, 30);
		myFont1 = new Font("Cambria", Font.ITALIC, 20);
		myFont2 = new Font("Cambria", Font.PLAIN, 17);
		myFont3 = new Font("Cambria", Font.BOLD, 17);

		panel = new JPanel();
		panel.setLayout(null);

		C1Label = new JLabel("Contribution");
		C1Label.setBounds(150, 100, 600, 40);
		C1Label.setFont(myFont);
		panel.add(C1Label);

		C2Label = new JLabel("1. MD Jarif Islam Jim  23-54486-3");
		C2Label.setBounds(100, 180, 600, 40);
		C2Label.setFont(myFont1);
		panel.add(C2Label);

		C3Label = new JLabel("2. MD Rakibul Hasan 23-54484-3");
		C3Label.setBounds(100, 220, 600, 40);
		C3Label.setFont(myFont1);
		panel.add(C3Label);

		C4Label = new JLabel("3. Arpa Saha         23-54519-3");
		C4Label.setBounds(100, 260, 600, 40);
		C4Label.setFont(myFont1);
		panel.add(C4Label);

		C5Label = new JLabel("4. Maria Al Amin  23-55106-3");
		C5Label.setBounds(100, 300, 600, 40);
		C5Label.setFont(myFont1);
		panel.add(C5Label);

		// Back Button
		backBtn = new JButton("Back");
		backBtn.setBounds(200, 380, 100, 35);
		backBtn.setFont(myFont3);
		panel.add(backBtn);

		img = new ImageIcon("jarif.jpg");
		imgLabel = new JLabel(img);
		imgLabel.setBounds(0, 0, 1000, 600);
		panel.add(imgLabel);

		this.add(panel);
		this.setVisible(true);

		// Action listener for the back button
		backBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Return to the LoginFrame
				new Login().setVisible(true); // Ensure this class exists
				dispose(); // Close the current frame
			}
		});
	}


}
