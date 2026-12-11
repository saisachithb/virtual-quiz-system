package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddQuestionDialog extends JDialog {
    public AddQuestionDialog(JFrame parent) {
        super(parent, "🚀 Launching New Question", true);
        setSize(400, 400);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));

        JTextField questionField = new JTextField();
        JTextField optA = new JTextField();
        JTextField optB = new JTextField();
        JTextField optC = new JTextField();
        JTextField optD = new JTextField();
        JTextField correct = new JTextField();

        panel.add(new JLabel("Q: What mind-boggler?"));
        panel.add(questionField);
        panel.add(new JLabel("A:")); panel.add(optA);
        panel.add(new JLabel("B:")); panel.add(optB);
        panel.add(new JLabel("C:")); panel.add(optC);
        panel.add(new JLabel("D:")); panel.add(optD);
        panel.add(new JLabel("Correct Option (A/B/C/D):")); panel.add(correct);

        JButton saveBtn = new JButton("💾 Save It!");
        JButton cancelBtn = new JButton("Cancel");
        JPanel dialogButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        dialogButtons.add(cancelBtn);
        dialogButtons.add(saveBtn);
        panel.add(new JLabel()); // spacer
        panel.add(dialogButtons);

        add(panel);

        cancelBtn.addActionListener(e -> dispose());

        saveBtn.addActionListener(e -> {
            String question = questionField.getText().trim();
            String[] options = {optA.getText().trim(), optB.getText().trim(), optC.getText().trim(), optD.getText().trim()};
            String correctStr = correct.getText().trim().toUpperCase();

            if (question.isEmpty() || options[0].isEmpty() || options[1].isEmpty() || options[2].isEmpty() || options[3].isEmpty() || correctStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "😬 Don't leave fields blank, brave quizmaster!");
                return;
            }

            char correctChar = correctStr.charAt(0);
            if (correctChar < 'A' || correctChar > 'D') {
                JOptionPane.showMessageDialog(this, "❌ Correct answer must be A, B, C, or D!");
                return;
            }

            Question q = new Question(question, options, correctChar);
            FileHandler.saveQuestion(q);
            JOptionPane.showMessageDialog(this, "✅ Saved successfully! Question added to the knowledge vault.");
            dispose();
        });

        setVisible(true);
    }
}
