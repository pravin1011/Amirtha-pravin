public class Score {
    private String username;
    private String category;
    private int marks;

    public Score() {}
    public Score(String username, String category, int marks){
        this.username = username;
        this.category = category;
        this.marks = marks;
    }

    public String getUsername(){ return username; }
    public String getCategory(){ return category; }
    public int getMarks(){ return marks; }
}
