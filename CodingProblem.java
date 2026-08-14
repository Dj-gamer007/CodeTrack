public class CodingProblem {
    private int id;
    private String question;
    private String topic;
    private String difficulty;
    private boolean solvedIndependently;
    private String dateSolved;
    private int timeTakenToSolve;
    private boolean favorite;
    private String notes;
    private String tags;
    private boolean revision;

    public CodingProblem(int id, String question, String topic, String difficulty,boolean solvedIndependently, String dateSolved, int timeTakenToSolve, boolean favorite, String notes, String tags, boolean revision) {

        this.id = id;
        this.question = question;
        this.topic = topic;
        this.difficulty = difficulty;
        this.solvedIndependently = solvedIndependently;
        this.dateSolved = dateSolved;
        this.timeTakenToSolve = timeTakenToSolve;
        this.favorite = favorite;
        this.notes = notes;
        this.tags = tags;
        this.revision = revision;
    }

    public int getId(){
        return id;
    }
    public String getQuestion() {
        return question;
    }

    public String getTopic() {
        return topic;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isSolvedIndependently() {
        return solvedIndependently;
    }
    public String getDateSolved(){
        return dateSolved;
    }

    public int getTimeTakenToSolve() {
        return timeTakenToSolve;
    }

    public boolean isFavorite(){
        return favorite;
    }
    public String getNotes(){
        return notes;
    }

    public String getTags(){
        return tags;
    }

    public boolean isRevision(){
        return revision;
    }

    public void setTopic(String topic){
        this.topic = topic;
    }
    
    public void setDifficulty(String difficulty){
        this.difficulty = difficulty;
    }

    public void setSolvedIndependently(boolean solvedIndependently){
        this.solvedIndependently = solvedIndependently;
    }

    public void setDateSolved(String dateSolved){
        this.dateSolved = dateSolved;
    }
    public void setTimeTakenToSolve(int timeTakenToSolve){
        this.timeTakenToSolve = timeTakenToSolve;
    }

    public void setFavorite(boolean favorite){
        this.favorite = favorite;
    }
    public void setNotes(String notes){
        this.notes = notes;
    } 

    public void setTags(String tags){
        this.tags = tags;
    }

    public void setRevision(boolean revision){
        this.revision = revision;
    }


}