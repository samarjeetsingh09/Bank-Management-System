package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class BankStatement extends JFrame implements ActionListener {

    String pinValue, email;
    JTextArea statementArea;
    JButton back;

    BankStatement(String pinValue, String email) {

        this.pinValue = pinValue;
        this.email = email;

        setTitle("Mini Statement");
        setSize(600, 500);
        setLocationRelativeTo(null); // center screen
        setLayout(new BorderLayout());

        // Heading
        JLabel heading = new JLabel("Mini Bank Statement", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(heading, BorderLayout.NORTH);

        // Text Area
        statementArea = new JTextArea();
        statementArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        statementArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(statementArea);
        add(scrollPane, BorderLayout.CENTER);

        // Back Button
        JPanel bottomPanel = new JPanel();
        back = new JButton("Back");
        back.addActionListener(this);
        bottomPanel.add(back);
        add(bottomPanel, BorderLayout.SOUTH);

        loadStatement();

        setVisible(true);
    }

    // 🔥 Load transactions from DB
    public void loadStatement() {
        try {
            Conn c = new Conn();

            ResultSet rs = c.st.executeQuery(
                "select * from bank where pin = '" + pinValue + 
                "' and email = '" + email + "'"
            );

            StringBuilder sb = new StringBuilder();
            sb.append("Date\t\tType\t\tAmount\n");
            sb.append("---------------------------------------------------\n");

            while (rs.next()) {
                sb.append(rs.getString("date"))
                  .append("\t")
                  .append(rs.getString("type"))
                  .append("\t\tRs ")
                  .append(rs.getString("amount"))
                  .append("\n");
            }

            statementArea.setText(sb.toString());

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new transaction(pinValue, email).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new BankStatement("", "");
    }
}
