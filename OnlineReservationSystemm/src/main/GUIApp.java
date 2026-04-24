package main;

import modules.Reservation;
import modules.Cancellation;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUIApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

class LoginFrame extends JFrame {
    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {
        setTitle("Online Reservation System - Login");
        setSize(350,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        JButton loginBtn = new JButton("Login");
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if(user.equals("admin") && pass.equals("admin123")) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                new MenuFrame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });

        setVisible(true);
    }
}

class MenuFrame extends JFrame {
    public MenuFrame() {
        setTitle("Online Reservation System - Menu");
        setSize(400,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,1));

        JButton bookBtn = new JButton("Book Ticket");
        JButton cancelBtn = new JButton("Cancel Ticket");
        JButton exitBtn = new JButton("Exit");

        add(bookBtn);
        add(cancelBtn);
        add(exitBtn);

        bookBtn.addActionListener(e -> ReservationGUI.bookTicket());
        cancelBtn.addActionListener(e -> CancellationGUI.cancelTicket());
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}

class ReservationGUI {
    public static void bookTicket() {
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField trainField = new JTextField();
        JTextField classField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField fromField = new JTextField();
        JTextField toField = new JTextField();

        Object[] message = {
            "Passenger Name:", nameField,
            "Age:", ageField,
            "Gender:", genderField,
            "Train Number:", trainField,
            "Class Type:", classField,
            "Journey Date:", dateField,
            "From:", fromField,
            "To:", toField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Book Ticket", JOptionPane.OK_CANCEL_OPTION);
        if(option == JOptionPane.OK_OPTION) {
            try {
                int age = Integer.parseInt(ageField.getText());
                int trainNo = Integer.parseInt(trainField.getText());
                Reservation.tickets.add(Reservation.pnrCounter + ":" + nameField.getText() + ":" +
                        trainNo + ":" + classField.getText() + ":" + dateField.getText() + ":" +
                        fromField.getText() + ":" + toField.getText());
                JOptionPane.showMessageDialog(null, "Ticket Booked! PNR: " + Reservation.pnrCounter);
                Reservation.pnrCounter++;
            } catch(Exception e) {
                JOptionPane.showMessageDialog(null, "Invalid input!");
            }
        }
    }
}

class CancellationGUI {
    public static void cancelTicket() {
        String pnrStr = JOptionPane.showInputDialog("Enter PNR to cancel:");
        try {
            int pnr = Integer.parseInt(pnrStr);
            boolean success = Reservation.cancelTicketByPNR(pnr);
            if(success) JOptionPane.showMessageDialog(null, "Ticket Cancelled!");
            else JOptionPane.showMessageDialog(null, "PNR Not Found");
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid PNR");
        }
    }
}
