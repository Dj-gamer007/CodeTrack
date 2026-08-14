public class TopicStats{
    private int totalProblems=0;
    private int solvedProblems=0;
    private int totalTimeTakenToSolve=0;
    
    
    //Creating a constructor TopicStats
    public TopicStats(int totalProblems,int solvedProblems, int totalTimeTakenToSolve){
        this.totalProblems = totalProblems;
        this.solvedProblems = solvedProblems;
        this.totalTimeTakenToSolve = totalTimeTakenToSolve;
    }
    
    //getter function
    public int getTotalProblems(){
        return totalProblems;
    }
    
    public int getSolvedProblems(){
        return solvedProblems;
    }

    public int getTotalTimeTakenToSolve() {
        return totalTimeTakenToSolve;
    }

    public void incrementTotalProblems(){
        totalProblems++;
    }
    
    public void incrementSolvedProblems(){
        solvedProblems++;
    }
    public void addTime(int time){
        totalTimeTakenToSolve+=time;
    }
    
}