import java.util.*;
import java.time.LocalDate;

public class SearchManager{
    public static void searchProblemByTopic(Scanner scan, ArrayList<CodingProblem>problems){
        System.out.println("Search Problems by Topic....");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("Enter the topic you want to search:");
        System.out.println();
        String search = scan.nextLine();
        boolean issearch = false;
        for(CodingProblem problem: problems){
            if(search.equalsIgnoreCase(problem.getTopic())){
                ProblemManager.displayProblem(problem);
                issearch = true;

            }
            
        }
        if(!issearch){
            System.out.println("No coding problems found");
        }
        
    }

    public static void searchProblemByQuestionName(Scanner scan, ArrayList<CodingProblem>problems){
        System.out.println("Search Problem by the Question Name.....");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("Enter the Question Name: ");
        String question = scan.nextLine();
        boolean isFound = false;
        for(CodingProblem problem: problems){
            if(problem.getQuestion().equalsIgnoreCase(question)){ 
                ProblemManager.displayProblem(problem);
                isFound = true;
                break;
            }
        
        }
        if(!isFound){
            System.out.println("No coding problem found with the given question name.");
        }
        
    }


    public static void searchByDifficulty(Scanner scan,ArrayList<CodingProblem>problems){
        if(!ProblemManager.hasProblems(problems)){
            return; 
        }

        System.out.println("========== SEARCH CODING PROBLEM ==========");
        System.out.println("Enter the Difficulty");
        String difficulty = scan.nextLine();
        if(ValidationUtils.isValidDifficulty(difficulty)){
            boolean isSearch = false;
            for(CodingProblem problem: problems){
                if(problem.getDifficulty().equalsIgnoreCase(difficulty)){
                    ProblemManager.displayProblem(problem);
                    isSearch = true;
                }
            
            }
            if(!isSearch){
                System.out.println("No problems found for the given difficulty.");
            }
        }
        else {
            System.out.println("Invalid difficulty level.");
            return;
        }
    }


    public static void searchBySolved(Scanner scan,ArrayList<CodingProblem>problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        System.out.println("========== SEARCH CODING PROBLEM ==========");
        System.out.println("Enter Yes or No");
        String input = scan.nextLine();
        if(ValidationUtils.isValidYesNo(input)){
            boolean result = input.equalsIgnoreCase("Yes");
            boolean isSearch = false;
            for(CodingProblem problem: problems){
                if(problem.isSolvedIndependently()==result){
                    ProblemManager.displayProblem(problem);
                    isSearch = true;
                }
            
            }
            if(!isSearch){
                System.out.println("No problems found for the given solved status.");
            }
        }
        else{
            System.out.println("Invalid input. Please enter Yes or No.");
            return;
        }

        
    }

    public static void searchByTag(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("========== SEARCH BY TAGS ==========");
        System.out.println("Enter tag to search:");
        String searchTag = scan.nextLine();
        searchTag = searchTag.trim();
        if (searchTag.isEmpty()) {
            System.out.println("Tag cannot be empty. Please try again.");
            return;
        }
        boolean isFound = false;
        for (CodingProblem problem : problems){
            String storedTags = problem.getTags();
        
            if (storedTags.equals("N/A")) {
                continue;
            }   
            String[] tagArray = storedTags.split(",");
            for (String tag : tagArray){
                tag = tag.trim();
                if (tag.equalsIgnoreCase(searchTag)){
                    ProblemManager.displayProblem(problem);
                    isFound = true;
                    break;
                }
            }
        
        }
        if (!isFound){
            System.out.println("No problems found with tag: " + searchTag);
        }
    }

    public static void searchByNotes(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return; 
        }
    
        System.out.println("========== SEARCH BY NOTES ==========");
        System.out.println("Enter keyword to search in notes:");
        String searchText = scan.nextLine();
        searchText = searchText.trim();
        if (searchText.isEmpty()) {
            System.out.println("Search keyword cannot be empty. Please try again.");
            return;
        }
        boolean isFound = false;
        for(CodingProblem problem:problems){
            String notes = problem.getNotes();
            if (notes.equals("N/A")) {
                continue;
            }
            if (notes.toLowerCase().contains(searchText.toLowerCase())){
                ProblemManager.displayProblem(problem);
                isFound = true;
            }
        }
        if (!isFound){
            System.out.println("No problems found with Notes: " + searchText);
        }
    
    }

    public static void searchByFavorite(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("========== SEARCH BY FAVORITE ==========");
        System.out.println("1. Favorite Problems");
        System.out.println("2. Non-Favorite Problems");
        System.out.println("3. Back");
        System.out.println("Enter your choice:");
        boolean isFound = false;
        int choice = InputUtils.readInt(scan);
        scan.nextLine();
        boolean favorite;
        switch(choice){
            case 1:
                favorite = true;
                break;
            case 2: 
                favorite = false;
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        for (CodingProblem problem : problems) {
            if (problem.isFavorite() == favorite){
                ProblemManager.displayProblem(problem);
                isFound = true;
            }
        }
        if(!isFound){
            if(favorite){
                System.out.println("No favorite problems found.");
            }
            else{
                System.out.println("No Non-favorite problems found.");
            }
        }
    
    }

    public static void searchByRevision(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("========== SEARCH BY REVISION ==========");
        System.out.println("1. Problems marked for Revision");
        System.out.println("2. Problems not marked for Revision");
        System.out.println("3. Back");
        System.out.println("Enter your choice:");
        boolean isFound = false;
        int choice = InputUtils.readInt(scan);
        scan.nextLine();
        boolean revision;
        switch(choice){
            case 1:
                revision = true;
                break;
            case 2:
                revision = false;
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        for(CodingProblem problem: problems){
            if (problem.isRevision() == revision){
                ProblemManager.displayProblem(problem);
                isFound = true;
            }
        }
    
        if(!isFound){
            if(revision){
                System.out.println("No Revision problems found.");
            }
            else{
                System.out.println("No Non-Revision problems found.");
            }
        }
    
    
    }

    public static void searchByDate(Scanner scan, ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("========== SEARCH BY DATE ==========");
        System.out.println("1. Search by Exact Date");
        System.out.println("2. Search by Date Range");
        System.out.println("3. Back");
        System.out.println("Enter your choice:");
        boolean isFound = false;
        int choice = InputUtils.readInt(scan);
        scan.nextLine();
        switch(choice){
            case 1:
                LocalDate searchDate = InputUtils.readValidDate(scan);
                for (CodingProblem problem : problems) {
                    if (problem.getDateSolved().equals("N/A")) {
                        continue;
                    }
                    LocalDate solvedDate = LocalDate.parse(problem.getDateSolved());
                    if (solvedDate.equals(searchDate)) {
                        ProblemManager.displayProblem(problem);
                        isFound = true;
                    }
                }
                if (!isFound) {
                    System.out.println("No problems found for this date.");
                } 
                break;
            case 2:
                LocalDate fromDate;
                LocalDate toDate;

                while (true) {
                    fromDate = InputUtils.readValidDate(scan);
                    toDate = InputUtils.readValidDate(scan);

                    if (!fromDate.isAfter(toDate)) {
                        break;
                    }

                    System.out.println("Invalid date range. Please try again.");
                }

                for (CodingProblem problem : problems) {
                    if (problem.getDateSolved().equals("N/A")) {
                        continue;
                    }

                    LocalDate solvedDate = LocalDate.parse(problem.getDateSolved());

                    if (!solvedDate.isBefore(fromDate) && !solvedDate.isAfter(toDate)) {
                        ProblemManager.displayProblem(problem);
                        isFound = true;
                    }
                }

                if (!isFound) {
                    System.out.println("No problems found in this date range.");
                }
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid choice.");
                return;
        }
    
    }

    public static void advancedFilter(Scanner scan, ArrayList<CodingProblem> problems){
        System.out.println("Use Advance Filter to Search the data Easily and Accurately");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        System.out.println("Enter the topic you want to search:");
        String topic = scan.nextLine();
        System.out.println("Enter the difficulty you want to search:");
        String difficulty = scan.nextLine();
        System.out.println("Enter the Solved Independently you want to search Tell whether 'Yes' or 'No'");
        String solved;
        while (true) {
            System.out.println("Enter Yes or No:");
            solved = scan.nextLine();

            if (ValidationUtils.isValidYesNo(solved)) {
                break;
            }

            System.out.println("Invalid input. Please enter Yes or No.");
        }
        boolean result = solved.equalsIgnoreCase("Yes");
        boolean isSearch = false;
        for(CodingProblem problem: problems){
            if(topic.equalsIgnoreCase(problem.getTopic()) && difficulty.equalsIgnoreCase(problem.getDifficulty()) && result == problem.isSolvedIndependently()){
                ProblemManager.displayProblem(problem);
                isSearch = true;
            }
        }
        if(!isSearch){
            System.out.println("No Problem Found");
        }
    }

    public static int difficultyToRank(String difficulty){
        if(difficulty.equalsIgnoreCase("Easy")){
            return 1;
        }
        else if(difficulty.equalsIgnoreCase("Medium")){
            return 2;
        }
        else if (difficulty.equalsIgnoreCase("Hard")){
            return 3;
        }
        return -1;
    
    }

    public static void sortByQuestionNameAlphabetically(ArrayList<CodingProblem> problems) {

        if (!ProblemManager.hasProblems(problems)) {
            return;
        }

        ArrayList<CodingProblem> sortedProblems = new ArrayList<>(problems);

        Collections.sort(sortedProblems, (p1, p2) -> p1.getQuestion().compareToIgnoreCase(p2.getQuestion()));

        System.out.println("===== SORTED BY QUESTION NAME (A-Z) =====");
        ProblemManager.viewProblems(sortedProblems);
    }


    public static void sortByTopic(ArrayList<CodingProblem> problems) {

        if (!ProblemManager.hasProblems(problems)) {
            return;
        }

        ArrayList<CodingProblem> sortedProblems = new ArrayList<>(problems);

        Collections.sort(sortedProblems, (p1, p2) -> p1.getTopic().compareToIgnoreCase(p2.getTopic()));

        System.out.println("===== SORTED BY TOPIC (A-Z) =====");
        ProblemManager.viewProblems(sortedProblems);
    }
    
    public static void sortByDifficulty(ArrayList<CodingProblem> problems) {

        if (!ProblemManager.hasProblems(problems)) {
            return;
        }

        ArrayList<CodingProblem> sortedProblems = new ArrayList<>(problems);

        Collections.sort(sortedProblems, (p1, p2) -> Integer.compare( difficultyToRank(p1.getDifficulty()), difficultyToRank(p2.getDifficulty())));

        System.out.println("===== SORTED BY DIFFICULTY =====");
        ProblemManager.viewProblems(sortedProblems);
    }

    public static void sortByTimeTaken(Scanner scan, ArrayList<CodingProblem> problems) {

        System.out.println("Sort the Problems by Time taken....");

        if (!ProblemManager.hasProblems(problems)) {
            return;
        }

        System.out.println("1.Ascending");
        System.out.println("2.Descending");

        int choice = InputUtils.readInt(scan);
        scan.nextLine();

        ArrayList<CodingProblem> sortedProblems = new ArrayList<>(problems);

        if (choice == 1) {

            Collections.sort(sortedProblems, (p1, p2) -> Integer.compare( p1.getTimeTakenToSolve(), p2.getTimeTakenToSolve()));

            ProblemManager.viewProblems(sortedProblems);

        } else if (choice == 2) {

            Collections.sort(sortedProblems, (p1, p2) -> Integer.compare( p2.getTimeTakenToSolve(), p1.getTimeTakenToSolve()));

            ProblemManager.viewProblems(sortedProblems);

        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void sortByDateSolved(ArrayList<CodingProblem> problems) {

        if (!ProblemManager.hasProblems(problems)) {
            return;
        }

        ArrayList<CodingProblem> sortedProblems = new ArrayList<>(problems);

        Collections.sort(sortedProblems, (p1, p2) -> {

            if (p1.getDateSolved().equals("N/A") && !p2.getDateSolved().equals("N/A")) {
                return 1;
            }

            else if (p2.getDateSolved().equals("N/A") && !p1.getDateSolved().equals("N/A")) {
                return -1;
            }

            else {
                return p1.getDateSolved().compareTo(p2.getDateSolved());
            }
        });

        System.out.println("===== SORTED BY DATE SOLVED =====");
        ProblemManager.viewProblems(sortedProblems);
    }
}