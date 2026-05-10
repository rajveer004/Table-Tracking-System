package ui;

import service.ReservationService;

import javax.swing.*;
import java.awt.event.*;

public class BookingForm extends JFrame {

    public BookingForm() {

        setTitle("Book Table");
        setSize(400, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel peopleLabel = new JLabel("People:");
        JTextField peopleField = new JTextField();

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField();

        JLabel timeLabel = new JLabel("Time (HH:mm):");
        JTextField timeField = new JTextField();

        JButton submitBtn = new JButton("Book");

        // Bounds
        nameLabel.setBounds(50, 50, 120, 25);
        nameField.setBounds(180, 50, 150, 25);

        peopleLabel.setBounds(50, 90, 120, 25);
        peopleField.setBounds(180, 90, 150, 25);

        dateLabel.setBounds(50, 130, 150, 25);
        dateField.setBounds(180, 130, 150, 25);

        timeLabel.setBounds(50, 170, 120, 25);
        timeField.setBounds(180, 170, 150, 25);

        submitBtn.setBounds(130, 230, 100, 30);

        // Add components
        add(nameLabel);
        add(nameField);

        add(peopleLabel);
        add(peopleField);

        add(dateLabel);
        add(dateField);

        add(timeLabel);
        add(timeField);

        add(submitBtn);

        // DATE AUTO FORMAT
        dateField.addKeyListener(new KeyAdapter() {

            public void keyReleased(KeyEvent e) {

                String text =
                        dateField.getText().replaceAll("-", "");

                // Only digits allowed
                if (!text.matches("\\d*")) {
                    text = text.replaceAll("[^\\d]", "");
                }

                if (text.length() > 8) {
                    text = text.substring(0, 8);
                }

                StringBuilder formatted =
                        new StringBuilder();

                for (int i = 0; i < text.length(); i++) {

                    formatted.append(text.charAt(i));

                    if ((i == 3 || i == 5)
                            && i != text.length() - 1) {

                        formatted.append("-");
                    }
                }

                dateField.setText(formatted.toString());
            }
        });

        // BUTTON ACTION
        submitBtn.addActionListener(e -> {

            try {

                String name =
                        nameField.getText().trim();

                String peopleText =
                        peopleField.getText().trim();

                String date =
                        dateField.getText().trim();

                String time =
                        timeField.getText().trim();

                // Validation
                if (name.isEmpty()
                        || peopleText.isEmpty()
                        || date.isEmpty()
                        || time.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "All fields are required!"
                    );

                    return;
                }

                int people;

                try {

                    people =
                            Integer.parseInt(peopleText);

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "People must be a number!"
                    );

                    return;
                }

                ReservationService service =
                        new ReservationService();

                String result =
                        service.bookTable(
                                name,
                                people,
                                date,
                                time
                        );

                JOptionPane.showMessageDialog(
                        null,
                        result
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error: " + ex.getMessage()
                );
            }
        });

        setVisible(true);
    }
}