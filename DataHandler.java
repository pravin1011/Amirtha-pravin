import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.util.*;

public class DataHandler {
    private static final String USERS_FILE = "data/users.json";
    private static final String QUESTIONS_FILE = "data/questions.json";
    private static final String SCORES_FILE = "data/scores.json";
    private static Gson gson = new Gson();

    // Users
    public static List<User> loadUsers() throws IOException {
        File file = new File(USERS_FILE);
        if(!file.exists()) file.createNewFile();
        Reader reader = new FileReader(file);
        List<User> users = gson.fromJson(reader, new TypeToken<List<User>>(){}.getType());
        reader.close();
        return users == null ? new ArrayList<>() : users;
    }

    public static void saveUsers(List<User> users) throws IOException {
        Writer writer = new FileWriter(USERS_FILE);
        gson.toJson(users, writer);
        writer.close();
    }

    public static boolean register(String username, String password) throws IOException {
        List<User> users = loadUsers();
        for(User u : users){
            if(u.getUsername().equals(username)) return false;
        }
        users.add(new User(username, password));
        saveUsers(users);
        return true;
    }

    public static boolean login(String username, String password) throws IOException {
        List<User> users = loadUsers();
        for(User u : users){
            if(u.getUsername().equals(username) && u.getPassword().equals(password)) return true;
        }
        return false;
    }

    // Questions
    public static List<Question> loadQuestions() throws IOException {
        File file = new File(QUESTIONS_FILE);
        if(!file.exists()) file.createNewFile();
        Reader reader = new FileReader(file);
        List<Question> questions = gson.fromJson(reader, new TypeToken<List<Question>>(){}.getType());
        reader.close();
        return questions == null ? new ArrayList<>() : questions;
    }

    public static List<Question> getRandomQuestions(String category) throws IOException {
        List<Question> all = loadQuestions();
        List<Question> filtered = new ArrayList<>();
        for(Question q : all){
            if(q.getCategory().equalsIgnoreCase(category)) filtered.add(q);
        }
        Collections.shuffle(filtered);
        return filtered.subList(0, Math.min(10, filtered.size()));
    }

    // Scores
    public static List<Score> loadScores() throws IOException {
        File file = new File(SCORES_FILE);
        if(!file.exists()) file.createNewFile();
        Reader reader = new FileReader(file);
        List<Score> scores = gson.fromJson(reader, new TypeToken<List<Score>>(){}.getType());
        reader.close();
        return scores == null ? new ArrayList<>() : scores;
    }

    public static void saveScore(String username, String category, int marks) throws IOException {
        List<Score> scores = loadScores();
        scores.add(new Score(username, category, marks));
        Writer writer = new FileWriter(SCORES_FILE);
        gson.toJson(scores, writer);
        writer.close();
    }
}
