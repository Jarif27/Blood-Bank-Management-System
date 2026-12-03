import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Login extends JFrame {
    JPanel panel;
    JLabel plaintextLabel, userLabel, passLabel, imgLabel;
    JTextField userTF;
    JPasswordField passTF;
    JButton loginBtn, exitBtn, signupBtn, descriptionBtn, contributionBtn;
    ImageIcon img;
    Color myColor;
    Font myFont, myFont1, myFont2, myFont3;

    public Login() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        myColor = new Color(51, 204, 255);
        myFont = new Font("Times New Roman", Font.ITALIC, 35);
        myFont1 = new Font("Cambria", Font.ITALIC, 20);
        myFont2 = new Font("Cambria", Font.PLAIN, 17);
        myFont3 = new Font("Cambria", Font.BOLD, 17);

        panel = new JPanel();
        panel.setLayout(null);

        plaintextLabel = new JLabel("The gift of blood is the gift of life");
        plaintextLabel.setBounds(250, 40, 600, 40);
        plaintextLabel.setFont(myFont);
        panel.add(plaintextLabel);

        userLabel = new JLabel("User Name:");
        userLabel.setBounds(350, 150, 200, 30);
        userLabel.setFont(myFont1);
        panel.add(userLabel);

        userTF = new JTextField();
        userTF.setBounds(460, 150, 200, 30);
        panel.add(userTF);

        passLabel = new JLabel("Password  :");
        passLabel.setBounds(350, 200, 150, 30);
        passLabel.setFont(myFont1);
        panel.add(passLabel);

        passTF = new JPasswordField();
        passTF.setBounds(460, 200, 200, 30);
        panel.add(passTF);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(400, 300, 100, 40);
        loginBtn.setFont(myFont3);
        panel.add(loginBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(530, 300, 100, 40);
        exitBtn.setFont(myFont3);
        panel.add(exitBtn);

        signupBtn = new JButton("Signup");
        signupBtn.setBounds(520, 360, 100, 40);
        signupBtn.setFont(myFont3);
        panel.add(signupBtn);

        descriptionBtn = new JButton("About Us");
        descriptionBtn.setBounds(220, 420, 150, 30);
        descriptionBtn.setFont(myFont3);
        panel.add(descriptionBtn);

        JLabel plaintLabel1 = new JLabel("Don't have an account?");
        plaintLabel1.setBounds(300, 360, 400, 30);
        plaintLabel1.setFont(myFont2);
        panel.add(plaintLabel1);

        contributionBtn = new JButton("Contribution");
        contributionBtn.setBounds(600, 420, 150, 30);
        contributionBtn.setFont(myFont3);
        panel.add(contributionBtn);

        img = new ImageIcon("rk.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(10, 10, 100, 100);
        panel.add(imgLabel);

        img = new ImageIcon("jarif.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 600);
        panel.add(imgLabel);

        this.add(panel);

        // Action Listeners
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String enteredUserID = userTF.getText().trim();
                String enteredPassword = new String(passTF.getPassword()).trim();

                // Check for empty fields
                if (enteredUserID.isEmpty() || enteredPassword.isEmpty()) {
                    JOptionPane.showMessageDialog(Login.this, "Please enter both user ID and password.", "Error !!!", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validate user credentials
                try (BufferedReader reader = new BufferedReader(new FileReader("UserInfo/userinfo.txt"))) {
                    String line;
                    boolean found = false;

                    while ((line = reader.readLine()) != null) {
                        String[] userData = line.split(",");
                        if (userData.length < 3) {
                            continue; // Skip lines that don't have enough data
                        }

                        String savedUserID = userData[0].trim();
                        String savedPassword = userData[1].trim();
                        String fullName = userData[2].trim();

                        // Check credentials
                        if (savedUserID.equals(enteredUserID) && savedPassword.equals(enteredPassword)) {
                            found = true;
                            JOptionPane.showMessageDialog(Login.this, "Login Successful !!!  Welcome " + fullName, "Success!", JOptionPane.INFORMATION_MESSAGE);
                            new DonorReceiver().setVisible(true); // Open dashboard with full name
                            dispose(); // Close login frame
                            break;
                        }
                    }

                    // If user not found
                    if (!found) {
                        JOptionPane.showMessageDialog(Login.this, "Invalid user ID or password.", "Error !!!", JOptionPane.ERROR_MESSAGE);
                    }

                } catch (IOException ioException) {
                    JOptionPane.showMessageDialog(Login.this, "Error reading user data.", "Error !!!", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action Listener for Exit Button
        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Action Listener for Signup Button
        signupBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close login frame
                new Signup().setVisible(true); // Open signup frame
				dispose();
            }
        });

        // Action Listener for About Us Button
        descriptionBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AboutUs().setVisible(true); // Open About Us frame
				dispose();
            }
        });

        // Action Listener for Contribution Button
        contributionBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Contribution().setVisible(true); // Open Contribution frame
				dispose();
            }
        });
    }

}
