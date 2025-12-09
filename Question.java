import java.util.List;

public class Question {
    private int id;
    private String category;
    private String question;
    private List<String> options;
    private String answer;

    public Question() {}
    public Question(int id, String category, String question, List<String> options, String answer){
        this.id = id;
        this.category = category;
        this.question = question;
        this.options = options;
        this.answer = answer;
    }

    public int getId(){ return id; }
    public String getCategory(){ return category; }
    public String getQuestion(){ return question; }
    public List<String> getOptions(){ return options; }
    public String getAnswer(){ return answer; }
}
