import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Signup extends JFrame {
    JPanel panel;
    JLabel plaintextLabel, userLabel, emailLabel, passLabel, confirmLabel;
    JTextField userTF, emailTF;
    JPasswordField passTF, confirmTF;
    JButton backBtn, submitBtn;
    ImageIcon img;
    Color myColor;
    Font myFont, myFont1;

    public Signup() {
        super("Blood Bank");
        this.setBounds(270, 130, 1000, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        myColor = new Color(51, 204, 255);
        myFont = new Font("Times New Roman", Font.ITALIC, 35);
        myFont1 = new Font("Cambria", Font.BOLD, 17);

        panel = new JPanel();
        panel.setLayout(null);

        plaintextLabel = new JLabel("The gift of blood is the gift of life");
        plaintextLabel.setBounds(250, 40, 600, 40);
        plaintextLabel.setFont(myFont);
        panel.add(plaintextLabel);

        userLabel = new JLabel("User Name: ");
        userLabel.setBounds(330, 150, 200, 30);
        userLabel.setFont(myFont1);
        panel.add(userLabel);

        userTF = new JTextField();
        userTF.setBounds(540, 150, 200, 30);
        panel.add(userTF);

        emailLabel = new JLabel("Email: ");
        emailLabel.setBounds(330, 200, 200, 30);
        emailLabel.setFont(myFont1);
        panel.add(emailLabel);

        emailTF = new JTextField();
        emailTF.setBounds(540, 200, 200, 30);
        panel.add(emailTF);

        passLabel = new JLabel("Password: ");
        passLabel.setBounds(330, 250, 200, 30);
        passLabel.setFont(myFont1);
        panel.add(passLabel);

        passTF = new JPasswordField();
        passTF.setBounds(540, 250, 200, 30);
        panel.add(passTF);

        confirmLabel = new JLabel("Confirm Password: ");
        confirmLabel.setBounds(330, 300, 200, 30);
        confirmLabel.setFont(myFont1);
        panel.add(confirmLabel);

        confirmTF = new JPasswordField();
        confirmTF.setBounds(540, 300, 200, 30);
        panel.add(confirmTF);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(400, 350, 100, 40);
        submitBtn.setFont(myFont1);
        panel.add(submitBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(580, 350, 100, 40);
        backBtn.setFont(myFont1);
        panel.add(backBtn);

        img = new ImageIcon("rk.jpg");
        JLabel imgLabel = new JLabel(img);
        imgLabel.setBounds(10, 10, 100, 100);
        panel.add(imgLabel);

        img = new ImageIcon("jarif.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(0, 0, 1000, 600);
        panel.add(imgLabel);

        this.add(panel);

        // Action Listener for Submit Button
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = userTF.getText().trim();
                String enteredEmail = emailTF.getText().trim();
                String enteredPassword = new String(passTF.getPassword()).trim();
                String confirmedPassword = new String(confirmTF.getPassword()).trim();

                // Validate inputs
                if (enteredUsername.isEmpty() || enteredEmail.isEmpty() || enteredPassword.isEmpty() || confirmedPassword.isEmpty()) {
                    JOptionPane.showMessageDialog(Signup.this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!enteredPassword.equals(confirmedPassword)) {
                    JOptionPane.showMessageDialog(Signup.this, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if the email is valid (simple regex check)
                if (!enteredEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                    JOptionPane.showMessageDialog(Signup.this, "Invalid email format.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if the username already exists
                try (BufferedReader reader = new BufferedReader(new FileReader("UserInfo/userinfo.txt"))) {
                    String line;
                    boolean userExists = false;

                    while ((line = reader.readLine()) != null) {
                        String[] userData = line.split(",");
                        if (userData.length < 3) {
                            continue; // Skip invalid lines
                        }

                        String savedUserID = userData[0].trim();
                        if (savedUserID.equals(enteredUsername)) {
                            userExists = true;
                            break;
                        }
                    }

                    if (userExists) {
                        JOptionPane.showMessageDialog(Signup.this, "Username already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                } catch (IOException ioException) {
                    JOptionPane.showMessageDialog(Signup.this, "Error reading user data.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Write the new user data to the file
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("UserInfo/userinfo.txt", true))) {
                    writer.write(enteredUsername + "," + enteredPassword + "," + enteredEmail);
                    writer.newLine();
                    JOptionPane.showMessageDialog(Signup.this, "Signup successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    // Close the signup frame and open the login frame
                    dispose(); // Close signup frame
                    new Login().setVisible(true); // Open login frame

                } catch (IOException ioException) {
                    JOptionPane.showMessageDialog(Signup.this, "Error saving user data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action Listener for Back Button
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close signup frame
                new Login().setVisible(true); // Open login frame
            }
        });
    }

    
}
