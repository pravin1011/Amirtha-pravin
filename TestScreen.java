import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.Collections;

public class TestScreen extends JFrame {
    private String username;
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup group;
    private JButton nextBtn;
    private JComboBox<String> categoryBox;

    public TestScreen(String username) {
        this.username = username;

        setTitle("Mock Test");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Select Category:"));
        categoryBox = new JComboBox<>(new String[]{"coding", "aptitude"});
        topPanel.add(categoryBox);
        JButton startBtn = new JButton("Start Test");
        topPanel.add(startBtn);
        add(topPanel, BorderLayout.NORTH);

        questionLabel = new JLabel("Question will appear here");
        add(questionLabel, BorderLayout.CENTER);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1));
        optionButtons = new JRadioButton[4];
        group = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            group.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        add(optionsPanel, BorderLayout.WEST);

        nextBtn = new JButton("Next");
        nextBtn.setEnabled(false);
        add(nextBtn, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> startTest());
        nextBtn.addActionListener(e -> nextQuestion());

        setVisible(true);
    }

    private void startTest() {
        String category = (String) categoryBox.getSelectedItem();
        try {
            questions = DataHandler.getRandomQuestions(category);
            if (questions.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No questions found in this category!");
                return;
            }
            currentIndex = 0;
            score = 0;
            showQuestion();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void showQuestion() {
        Question q = questions.get(currentIndex);
        questionLabel.setText("<html>" + q.getQuestion() + "</html>");
        List<String> opts = q.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText(opts.get(i));
        }
        group.clearSelection();
        nextBtn.setEnabled(true);
    }

    private void nextQuestion() {
        Question q = questions.get(currentIndex);
        String selected = null;
        for (JRadioButton btn : optionButtons) {
            if (btn.isSelected()) selected = btn.getText();
        }
        if (selected != null && selected.equals(q.getAnswer())) score++;

        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            finishTest();
        }
    }

    private void finishTest() {
        try {
            DataHandler.saveScore(username, (String) categoryBox.getSelectedItem(), score);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        JOptionPane.showMessageDialog(this, "Test Completed! Your Score: " + score);
        dispose();
        new ScoreScreen(username);
    }
}
