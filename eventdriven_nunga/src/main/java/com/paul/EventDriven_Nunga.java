package com.paul;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EventDriven_Nunga extends JFrame {



    JPanel inputPanel; 
    JLabel lblFirstName;
    JLabel lblLastName;
    JLabel lblMiddleName;
    JLabel lblMobileNumber;
    JLabel lblEmail;

     

    JTextField txtFirstName;
    JTextField txtLastName;
    JTextField txtMiddleName;
    JTextField txtMobileNumber;
    JTextField txtEmail;

 

    JButton btnSubmit;
    JButton btnClearAll;
    JFrame outputFrame;
    JTextArea outputArea;
    JButton btnOkay;

 

    public EventDriven_Nunga() {

        setTitle("INPUT");
        setSize(430, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inputPanel = new JPanel();
        inputPanel.setLayout(null);
        lblFirstName = new JLabel("First Name:");
        lblFirstName.setBounds(140, 20, 150, 25);
        lblFirstName.setHorizontalAlignment(SwingConstants.CENTER);
        inputPanel.add(lblFirstName);
        txtFirstName = new JTextField();
        txtFirstName.setBounds(80, 50, 270, 30);
        inputPanel.add(txtFirstName);
        lblLastName = new JLabel("Last Name:");
        lblLastName.setBounds(140, 85, 150, 25);
        lblLastName.setHorizontalAlignment(SwingConstants.CENTER);
        inputPanel.add(lblLastName);
        txtLastName = new JTextField();
        txtLastName.setBounds(80, 115, 270, 30);
        inputPanel.add(txtLastName);



 

        lblMiddleName = new JLabel("Middle Name:");
        lblMiddleName.setBounds(140, 150, 150, 25);
        lblMiddleName.setHorizontalAlignment(SwingConstants.CENTER);
        inputPanel.add(lblMiddleName);
        txtMiddleName = new JTextField();
        txtMiddleName.setBounds(80, 180, 270, 30);
        inputPanel.add(txtMiddleName);


        lblMobileNumber = new JLabel("Mobile Number:");
        lblMobileNumber.setBounds(140, 215, 150, 25);
        lblMobileNumber.setHorizontalAlignment(SwingConstants.CENTER);
        inputPanel.add(lblMobileNumber);
        txtMobileNumber = new JTextField();
        txtMobileNumber.setBounds(80, 245, 270, 30);
        inputPanel.add(txtMobileNumber);

 

        lblEmail = new JLabel("Email Address:");
        lblEmail.setBounds(140, 280, 150, 25);
        lblEmail.setHorizontalAlignment(SwingConstants.CENTER);
        inputPanel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(80, 310, 270, 30);
        inputPanel.add(txtEmail);



        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(80, 350, 125, 35);
        inputPanel.add(btnSubmit);
        btnClearAll = new JButton("Clear All");
        btnClearAll.setBounds(225, 350, 125, 35);
        inputPanel.add(btnClearAll);
        add(inputPanel);
        btnSubmit.addActionListener(new btnSubmit());
        btnClearAll.addActionListener(new btnClearAll());
        setVisible(true);

    }



    class btnSubmit implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            outputFrame = new JFrame("OUTPUT");
            outputFrame.setSize(450, 350);
            outputFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            outputFrame.setLocationRelativeTo(null);
            JPanel outputPanel = new JPanel();
            outputPanel.setLayout(null);
            outputArea = new JTextArea();
            outputArea.setEditable(false);
            outputArea.setFont(new Font("Arial", Font.PLAIN, 16));
            outputArea.setText("First Name:       " + txtFirstName.getText() + "\n"
             + "Last Name:        " + txtLastName.getText() + "\n"
             + "Middle Name:      " + txtMiddleName.getText() + "\n"
             + "Mobile No.:       " + txtMobileNumber.getText() + "\n"
            + "Email Add.:       " + txtEmail.getText());

            outputArea.setBounds(25, 25, 385, 190);
            outputArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            outputPanel.add(outputArea);
            btnOkay = new JButton("Okay");
            btnOkay.setBounds(170, 235, 100, 35);
            outputPanel.add(btnOkay);
            btnOkay.addActionListener(new btnOkay());
            outputFrame.add(outputPanel);
            outputFrame.setVisible(true);
            btnSubmit.setEnabled(false);
        }
    }

    class btnClearAll implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            txtFirstName.setText("");
            txtLastName.setText("");
            txtMiddleName.setText("");
            txtMobileNumber.setText("");
            txtEmail.setText("");

            if (outputFrame != null) {
                outputFrame.dispose();
                outputFrame = null;
            }

            btnSubmit.setEnabled(true);
            txtFirstName.requestFocus();

        }
    }

    class btnOkay implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (outputFrame != null) {
                outputFrame.dispose();
                outputFrame = null;

            }

            txtFirstName.setText("");
            txtLastName.setText("");
            txtMiddleName.setText("");
            txtMobileNumber.setText("");
            txtEmail.setText("");
            btnSubmit.setEnabled(true);
            txtFirstName.requestFocus();

        }


    }

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            @Override

            public void run() {
                new EventDriven_Nunga();

            }

        });

    }

}