import java.util.*;
import java.time.LocalDate;

public class ProblemManager{
    public static void addProblem(Scanner scan,ArrayList<CodingProblem>problems){

        System.out.println("Add Coding Problem selected....");
        int id = generateNextId(problems);
        System.out.println("Enter the Question Name:");
        String question = scan.nextLine();

        System.out.println("Enter the topic you have learned:");
        String topic = scan.nextLine();

        System.out.println("Enter the level of difficulty you faced to solve the problem:");
        String difficulty;
        while(true){
            System.out.println("Enter Difficulty (Easy/Medium/Hard):");
            difficulty = scan.nextLine();

            if(ValidationUtils.isValidDifficulty(difficulty)){
                break;
            }
            System.out.println("Invalid difficulty.");
        }
                    
        System.out.println("Have you Solved the problem independently? (true/false):");
        boolean solvedIndependently = InputUtils.readBoolean(scan);

        String dateSolved = LocalDate.now().toString();
        if(solvedIndependently){
            System.out.println("Problem solved in the date: "+ dateSolved);
        }
        else{
            dateSolved = "N/A";
            System.out.println("Problem not solved independently.");
        }
        System.out.println("Enter the time taken to solve the problem (in minutes):");
        int timeTakenToSolve = InputUtils.readPositiveInt(scan);
        scan.nextLine();

        System.out.println("Is this your favourite problem? (true/false):");
        boolean favorite = InputUtils.readBoolean(scan);
        scan.nextLine();

        System.out.println("Enter your personal notes for this problem (or press Enter to skip):");
        String notes = scan.nextLine();
        if (notes.isEmpty()){
            notes = "N/A";
        }

        System.out.println("Enter your Tags for this problem (or press Enter to skip):");
        String tags = scan.nextLine();
        if (tags.isEmpty()){
            tags = "N/A";
        }
        tags = ValidationUtils.normalizeTags(tags);

        System.out.println("Is this problem needs revision? (true/false):");
        boolean revision = InputUtils.readBoolean(scan);
        scan.nextLine();

        CodingProblem input = new CodingProblem(id,question,topic,difficulty,solvedIndependently,dateSolved,timeTakenToSolve,favorite,notes,tags,revision);
        problems.add(input);   
        System.out.println("Coding problem added successfully."); 
    }
    
    public static void viewProblems(ArrayList<CodingProblem>problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("View All Problems....");
        for (CodingProblem problem : problems) {
            ProblemManager.displayProblem(problem);
        }
    
    }

    public static void updateCodingProblem(Scanner scan,ArrayList<CodingProblem>problems){
        System.out.println("========== UPDATE CODING PROBLEM ==========");
        System.out.println("Enter the question name:");
        String question = scan.nextLine();
        boolean isMatch = false;
        for(CodingProblem problem: problems){
            if(problem.getQuestion().equalsIgnoreCase(question)){
                isMatch = true;
                System.out.println("What do you want to update?");
                int choice;
                System.out.println("1. Topic");
                System.out.println("2. Difficulty");
                System.out.println("3. Solved Status");
                System.out.println("4. Time Taken");
                System.out.println("5. Notes");
                System.out.println("6. Tags");
                System.out.println("7. Exit");
                choice = InputUtils.readInt(scan);
                scan.nextLine();
                switch(choice){
                    case 1:
                        System.out.println("Current Topic:" + problem.getTopic());
                        System.out.println("Enter new topic:");
                        String topic = scan.nextLine();
                        problem.setTopic(topic);
                        System.out.println("Topic updated successfully.");
                        System.out.println("New Topic:" + topic);
                        break;
                    case 2:
                        System.out.println("Current Difficulty:" + problem.getDifficulty());
                        System.out.println("Enter new Difficulty:");
                        String difficulty;
                        while(true){
                            System.out.println("Enter new Difficulty (Easy/Medium/Hard):");
                            difficulty = scan.nextLine();
                            if(ValidationUtils.isValidDifficulty(difficulty)){
                                break;
                            }

                            System.out.println("Invalid difficulty.");
                        }
                        problem.setDifficulty(difficulty);
                        System.out.println("Difficulty updated successfully.");
                        System.out.println("New Difficulty:" + difficulty);
                        break;
                    case 3:
                        System.out.println("Current Solved Status:" + problem.isSolvedIndependently());
                        System.out.println("Enter new solved status (true/false):");
                        boolean solvedIndependently = InputUtils.readBoolean(scan);
                        problem.setSolvedIndependently(solvedIndependently);
                        if(solvedIndependently){
                            problem.setDateSolved(LocalDate.now().toString());
                        }
                        else{
                            problem.setDateSolved("N/A");
                        }
                        scan.nextLine(); 
                        System.out.println("Solved status updated successfully.");
                        System.out.println("New solvedIndependently:" + solvedIndependently);
                        break;
                    case 4: 
                        System.out.println("Current TimeTaken:" + problem.getTimeTakenToSolve());
                        System.out.println("Enter new timeTakenToSolve:");
                        int timeTakenToSolve = InputUtils.readPositiveInt(scan);
                        scan.nextLine();  
                        problem.setTimeTakenToSolve(timeTakenToSolve);
                        System.out.println("Time  Taken status updated successfully.");
                        System.out.println("New Time Taken :" + timeTakenToSolve);
                        break;
                    case 5:
                        System.out.println("Current Notes: " + problem.getNotes());
                        System.out.println("Enter new notes (or press Enter to keep it empty):");
                        String notes = scan.nextLine();
                        if (notes.isEmpty()) {
                            notes = "N/A";
                        }      
                        problem.setNotes(notes);
                        System.out.println("Notes updated successfully.");
                        break;
                    case 6:
                        System.out.println("Current Tags: " + problem.getTags());
                        System.out.println("Enter new Tags (or press Enter to remove tags):");
                        String tags = scan.nextLine();
                        if (tags.isEmpty()) {
                            tags = "N/A";
                        }
                        tags = ValidationUtils.normalizeTags(tags);
                        problem.setTags(tags);
                        System.out.println("Tags updated successfully.");
                        break;
                    case 7:
                        System.out.println("Update cancelled.");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
                
                break;

            }
        
        }
        if(!isMatch){
            System.out.println("Problem Not Found");
        }
        
    }
        
    
    public static void deleteCodingProblem(Scanner scan,ArrayList<CodingProblem>problems){
        System.out.println("========== DELETE CODING PROBLEM ==========");
        System.out.println("Enter the question name:");
        String question = scan.nextLine();
        boolean isFound = false;
        for(int i=0;i<problems.size();i++){
            if(problems.get(i).getQuestion().equalsIgnoreCase(question)){
                isFound = true;
                problems.remove(i);
                System.out.println("Problem deleted successfully.");
                break;
            }
        }
        if(!isFound){
            System.out.println("Problem not found.");
        }
    }



    //Version 2.0
    public static void markFavoriteProblem(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        System.out.println("Enter the Question Name:");
        String question = scan.nextLine();

        boolean isFound = false;

        for(CodingProblem problem : problems){
            if(problem.getQuestion().equalsIgnoreCase(question)){

                System.out.println("Current Favourite: " + problem.isFavorite());

                System.out.println("Do you want to change it? (true/false):");
                boolean favorite = InputUtils.readBoolean(scan);
                scan.nextLine();

                problem.setFavorite(favorite);

                System.out.println("Favourite status updated successfully.");

                isFound = true;
                break;
            }
        }

        if(!isFound){
            System.out.println("Question not found.");
            System.out.println("Please enter a valid question name.");
        }

    }

    public static void viewFavoriteProblem(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        boolean isFound = false;

        System.out.println("Favourite Problems....");

        for(CodingProblem problem : problems){
            if(problem.isFavorite()){
                ProblemManager.displayProblem(problem);
                isFound = true;
            }
        }
        if(!isFound){
            System.out.println("No favourite problems found.");
        }
    }

    public static void markRevisionProblem(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        System.out.println("Enter the Question Name:");
        String question = scan.nextLine();

        boolean isFound = false;

        for(CodingProblem problem : problems){
            if(problem.getQuestion().equalsIgnoreCase(question)){
                System.out.println("Current Revision Problem: " + problem.isRevision());

                System.out.println("Do you want to change it? (true/false):");
                boolean revision = InputUtils.readBoolean(scan);
                scan.nextLine();

                problem.setRevision(revision);

                System.out.println("Revision status updated successfully.");

                isFound = true;
                break;
            }
        }

        if(!isFound){
            System.out.println("Question not found.");
            System.out.println("Please enter a valid question name.");
        }
    }

    
    public static void viewRevisionProblem(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        boolean isFound = false;

        System.out.println("Revision Problems....");

        for(CodingProblem problem : problems){
            if(problem.isRevision()){
                ProblemManager.displayProblem(problem);
                isFound = true;
            }
        }
        if(!isFound){
            System.out.println("No Revision problems found.");
        }
    }

    public static int generateNextId(ArrayList<CodingProblem>problems){
        int highestId = 0;
        for(CodingProblem problem: problems){
            if(problem.getId()>highestId){
                highestId = problem.getId();
            }
        }
        return highestId+1;
    }

    public static boolean hasProblems(ArrayList<CodingProblem> problems) {
        if (problems.isEmpty()) {
            System.out.println("No coding problems found.");
            System.out.println();
            System.out.println("Please add a coding problem first.");
            return false;
        }
        return true;
    }

    public static void displayProblem(CodingProblem problem){
        System.out.println("---------------------");
        System.out.println("Id: " + problem.getId());
        System.out.println("Question: " + problem.getQuestion());
        System.out.println("Topic: " + problem.getTopic());
        System.out.println("Difficulty: " + problem.getDifficulty());

        String solved = problem.isSolvedIndependently() ? "Yes" : "No";
        System.out.println("Solved independently: " + solved);

        System.out.println("Date Solved: " + problem.getDateSolved());

        System.out.println("Time Taken: " + problem.getTimeTakenToSolve() + " Minutes");

        String favorite = problem.isFavorite() ? "Yes" : "No";
        System.out.println("Favourite Problem: " + favorite);
        System.out.println("Notes: " + problem.getNotes());
        System.out.println("Tags: " + problem.getTags());
        String revision = problem.isRevision() ? "Yes" : "No";
        System.out.println("Revision Problem: " + revision);
        System.out.println("---------------------");
    }

}
