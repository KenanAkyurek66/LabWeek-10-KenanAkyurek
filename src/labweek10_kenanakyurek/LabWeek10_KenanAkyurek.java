/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labweek10_kenanakyurek;

import javax.swing.*;
import java.awt.*;

public class LabWeek10_KenanAkyurek extends JFrame {

    private JTextField nameField;
    private JComboBox<String> workshopBox;

    private JRadioButton morningButton;
    private JRadioButton afternoonButton;
    private ButtonGroup sessionGroup;

    private JCheckBox materialsCheckBox;

    private JLabel totalLabel;
    private JLabel warningLabel;

    private JTextArea summaryArea;

    private JButton confirmButton;
    private JButton clearButton;

    public LabWeek10_KenanAkyurek() {

        setTitle("Workshop Registration Form");
        setSize(750, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(8, 1, 5, 5));
        formPanel.setBorder(
                BorderFactory.createTitledBorder("Workshop registration")
        );

        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        namePanel.add(new JLabel("Participant name:"));

        nameField = new JTextField(20);

        namePanel.add(nameField);

        JPanel workshopPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        workshopPanel.add(new JLabel("Workshop:"));

        workshopBox = new JComboBox<>(
                new String[]{
                    "Select workshop",
                    "Robotics",
                    "Design",
                    "Coding"
                }
        );

        workshopPanel.add(workshopBox);

        JPanel sessionPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        sessionPanel.add(new JLabel("Session:"));

        morningButton =
                new JRadioButton("Morning");

        afternoonButton =
                new JRadioButton("Afternoon");

        sessionGroup = new ButtonGroup();

        sessionGroup.add(morningButton);
        sessionGroup.add(afternoonButton);

        sessionPanel.add(morningButton);
        sessionPanel.add(afternoonButton);

        JPanel materialPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        materialPanel.add(
                new JLabel("Optional materials:")
        );

        materialsCheckBox =
                new JCheckBox("Materials kit (+30 TL)");

        materialPanel.add(materialsCheckBox);

        JPanel totalPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        totalPanel.add(new JLabel("Total fee:"));

        totalLabel = new JLabel("0 TL");

        totalPanel.add(totalLabel);

        JPanel buttonPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        confirmButton = new JButton("Confirm");
        clearButton = new JButton("Clear");

        buttonPanel.add(confirmButton);
        buttonPanel.add(clearButton);

        JPanel warningPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        warningLabel = new JLabel(" ");

        warningPanel.add(warningLabel);

        formPanel.add(namePanel);
        formPanel.add(workshopPanel);
        formPanel.add(sessionPanel);
        formPanel.add(materialPanel);
        formPanel.add(totalPanel);
        formPanel.add(buttonPanel);
        formPanel.add(warningPanel);

        JPanel summaryPanel =
                new JPanel(new BorderLayout());

        summaryPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Registration summary"
                )
        );

        summaryArea =
                new JTextArea(12, 25);

        summaryArea.setEditable(false);

        summaryPanel.add(
                new JScrollPane(summaryArea),
                BorderLayout.CENTER
        );

        JPanel centerPanel =
                new JPanel(
                        new GridLayout(1, 2, 10, 10)
                );

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 10, 10
                )
        );

        centerPanel.add(formPanel);
        centerPanel.add(summaryPanel);

        add(centerPanel, BorderLayout.CENTER);

        workshopBox.addActionListener(
                e -> updateTotalFee()
        );

        materialsCheckBox.addActionListener(
                e -> updateTotalFee()
        );

        confirmButton.addActionListener(
                e -> confirmRegistration()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );

        setVisible(true);
    }

    private void updateTotalFee() {

        int total = 0;

        String workshop =
                (String) workshopBox.getSelectedItem();

        if ("Robotics".equals(workshop)) {

            total = 150;

        } else if ("Design".equals(workshop)) {

            total = 100;

        } else if ("Coding".equals(workshop)) {

            total = 120;
        }

        if (total > 0
                && materialsCheckBox.isSelected()) {

            total += 30;
        }

        totalLabel.setText(
                total + " TL"
        );
    }

    private void confirmRegistration() {

        String name =
                nameField.getText().trim();

        String workshop =
                (String) workshopBox.getSelectedItem();

        if (name.isEmpty()) {

            warningLabel.setText(
                    "Enter participant name."
            );

            return;
        }

        if (workshopBox.getSelectedIndex() == 0) {

            warningLabel.setText(
                    "Select a workshop."
            );

            return;
        }

        if (!morningButton.isSelected()
                && !afternoonButton.isSelected()) {

            warningLabel.setText(
                    "Select a session."
            );

            return;
        }

        warningLabel.setText(" ");

        String session;

        if (morningButton.isSelected()) {

            session = "Morning";

        } else {

            session = "Afternoon";
        }

        String materials;

        if (materialsCheckBox.isSelected()) {

            materials = "Yes";

        } else {

            materials = "No";
        }

        summaryArea.setText(
                "Name: " + name
                + "\nWorkshop: " + workshop
                + "\nSession: " + session
                + "\nMaterials kit: " + materials
                + "\nTotal fee: "
                + totalLabel.getText()
        );
    }

    private void clearForm() {

        nameField.setText("");

        workshopBox.setSelectedIndex(0);

        sessionGroup.clearSelection();

        materialsCheckBox.setSelected(false);

        warningLabel.setText(" ");

        summaryArea.setText("");

        totalLabel.setText("0 TL");
    }

    public static void main(String[] args) {

        new LabWeek10_KenanAkyurek();
    }
}
