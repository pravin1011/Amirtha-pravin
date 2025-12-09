import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class ScoreScreen extends JFrame {
    private String username;

    public ScoreScreen(String username) {
        this.username = username;

        setTitle("Previous Scores");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columns = {"Category", "Score"};
        Object[][] data = {};

        try {
            List<Score> scores = DataHandler.loadScores();
            data = scores.stream()
                    .filter(s -> s.getUsername().equals(this.username))
                    .map(s -> new Object[]{s.getCategory(), s.getMarks()})
                    .toArray(Object[][]::new);
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        JTable table = new JTable(data, columns);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Test");
        backBtn.addActionListener(e -> {
            dispose();
            new TestScreen(username);
        });
        add(backBtn, BorderLayout.SOUTH);

        setVisible(true);
    }
}
