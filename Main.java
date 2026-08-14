//CodeTrack — Personal Coding Practice Analyzer Project 

//importing the neccessary library for the project
import java.util.*;
import java.io.IOException;



public class Main {

    public static void problemManagementMenu(Scanner scan, ArrayList<CodingProblem> problems){
        int problemChoice;
	    do {
		    System.out.println("========== PROBLEM MANAGEMENT ==========");
		    System.out.println("---------------------");
		    System.out.println("1. Add");
		    System.out.println("2. View");
		    System.out.println("3. Update");
		    System.out.println("4. Delete");
	    	System.out.println("5. Favorite");
		    System.out.println("6. Revision");
		    System.out.println("7. Back");
		    System.out.println("---------------------");
		    System.out.println("Enter your choice:");

		    problemChoice = InputUtils.readInt(scan);
		    scan.nextLine();
		    switch(problemChoice) {
		        case 1:
				    ProblemManager.addProblem(scan,problems);
				    break;
			    case 2:
				    ProblemManager.viewProblems(problems);
				    break;
			    case 3:
				    ProblemManager.updateCodingProblem(scan,problems);
				    break;
			    case 4:
				    ProblemManager.deleteCodingProblem(scan,problems);
				    break;
			    case 5:
				    System.out.println("========== FAVOURITE PROBLEMS ==========");
				    System.out.println("1. Mark/Unmark Favorite Problem");
				    System.out.println("2. View Favorite Problems");
				    System.out.println("3. Back");
				    System.out.println("Enter your choice:");
				    int favouriteChoice = InputUtils.readInt(scan);
				    scan.nextLine();
				    switch(favouriteChoice) {
				        case 1:
					        ProblemManager.markFavoriteProblem(scan, problems);
					        break;
				        case 2:
					        ProblemManager.viewFavoriteProblem(problems);
					        break;
				        case 3:
					        break;
				        default:
					        System.out.println("Invalid Choice");
				    }
				    break;
			    case 6:
				    System.out.println("========== REVISION PROBLEMS ==========");
				    System.out.println("1. Mark/Unmark Revision Problem");
				    System.out.println("2. View Revision Problems");
				    System.out.println("3. Back");
				    System.out.println("Enter your choice:");
				    int revisionChoice = InputUtils.readInt(scan);
				    scan.nextLine();
				    switch(revisionChoice) {
				    case 1:
					    ProblemManager.markRevisionProblem(scan, problems);
					    break;
				    case 2:
					    ProblemManager.viewRevisionProblem(problems);
					    break;
				    case 3:
					    break;
				    default:
					    System.out.println("Invalid Choice");
				    }
				    break;
			        case 7:
				        break;
			        default:
				        System.out.println("Invalid Choice");
		    }
	        
	    } while(problemChoice!=7);
    }
    
    public static void searchMenu(Scanner scan, ArrayList<CodingProblem> problems){
        int searchChoice;
	    do {
		    System.out.println("========== SEARCH & FILTER ==========");
		    System.out.println("-----------------------------");
		    System.out.println("1. Search by Topic");
		    System.out.println("2. Search by Question Name");
		    System.out.println("3. Search by Difficulty");
		    System.out.println("4. Search by Solved Status");
            System.out.println("5. Search by Tags");
            System.out.println("6. Search by Notes");
            System.out.println("7. Search by Favorite");
            System.out.println("8. Search by Revision");
            System.out.println("9. Search by Date");
		    System.out.println("10. Advanced Filter");
		    System.out.println("-----------------------------");
		    System.out.println("11. Sort by Question Name");
		    System.out.println("12. Sort by Topic");
		    System.out.println("13. Sort by Difficulty");
		    System.out.println("14. Sort by Time Taken");
		    System.out.println("15. Sort by Date Solved");
		    System.out.println("-----------------------------");
		    System.out.println("16. Back");
		    System.out.println("-----------------------------");
		    System.out.println("Enter your choice:");

		    searchChoice = InputUtils.readInt(scan);
		    scan.nextLine();
		    switch(searchChoice) {
			    case 1:
				    SearchManager.searchProblemByTopic(scan,problems);
				    break;
			    case 2:
				    SearchManager.searchProblemByQuestionName(scan,problems);
				    break;
			    case 3:
				    SearchManager.searchByDifficulty(scan,problems);
				    break;
			    case 4:
				    SearchManager.searchBySolved(scan,problems);
				    break;
                case 5:
                    SearchManager.searchByTag(scan,problems);
                    break;
                case 6:
                    SearchManager.searchByNotes(scan,problems);
                    break;
                case 7:
                    SearchManager.searchByFavorite(scan,problems);
                    break;
                case 8:
                    SearchManager.searchByRevision(scan,problems);
                    break;
                case 9:
                    SearchManager.searchByDate(scan,problems);
                    break;
			    case 10:
				    SearchManager.advancedFilter(scan,problems);
				    break;
				case 11:
				    SearchManager.sortByQuestionNameAlphabetically(problems);
				    break;
			    case 12:
				    SearchManager.sortByTopic(problems);
				    break;
			    case 13:
				    SearchManager.sortByDifficulty(problems);
				    break;
			    case 14:
				    SearchManager.sortByTimeTaken(scan,problems);
				    break;
			    case 15:
				    SearchManager.sortByDateSolved(problems);
				    break;
			    case 16:
				    break;
			    default:
				    System.out.println("Invalid Choice");
		    }

	    } while(searchChoice!=16);
    }
    
    public static void reportMenu(Scanner scan, ArrayList<CodingProblem> problems){
        int reportChoice;
	    do {
		    System.out.println("========== REPORTS ==========");
	        System.out.println("-----------------------------");
		    System.out.println("1. Weekly Progress Report");
		    System.out.println("2. Monthly Progress Report");
		    System.out.println("3. Practice Dashboard");
		    System.out.println("4. Daily Coding Streak");
		    System.out.println("5. Recent 5 Solved Problems");
		    System.out.println("6. Difficulty Summary");
		    System.out.println("7. Back");
		    System.out.println("-----------------------------");
		    System.out.println("Enter your choice:");

		    reportChoice = InputUtils.readInt(scan);
		    scan.nextLine();
		    switch(reportChoice) {
		        case 1:
				    ReportManager.weeklyProgressReport(problems);
				    break;
			    case 2:
				    ReportManager.monthlyProgressReport(problems);
				    break;
				case 3:
				    Dashboard.practiceDashboard(problems);
				    break;
			    case 4:
				    Dashboard.dailyCodingStreak(problems);
				    break;
			    case 5:
				    ReportManager.recentFiveSolvedProblems(problems);
			    	break;
			    case 6:
				    ReportManager.difficultySummary(problems);
				    break;
				case 7:
				    break;
			    default:
				    System.out.println("Invalid Choice");
		    }
	    } while(reportChoice!=7);
    }
    
    
    public static void statisticsMenu(Scanner scan, ArrayList<CodingProblem> problems){
        int statisticsChoice;
	    do {
	        System.out.println("========== STATISTICS ==========");
		    System.out.println("-----------------------------");
		    System.out.println("1. Overall Success Percentage");
		    System.out.println("2. Weakest Topic");
		    System.out.println("3. Strongest Topic");
		    System.out.println("4. Topic Statistics");
		    System.out.println("5. Most Practiced Topic");
		    System.out.println("6. Least Practiced Topic");
		    System.out.println("7. Average Time by Topic");
		    System.out.println("8. Overall Average Solving Time");
		    System.out.println("9. Total Coding Time");
		    System.out.println("10. Total Independently Solved Problems");
		    System.out.println("11. Top 3 Most Time-Consuming Problems");
            System.out.println("12. Most Solved Difficulty");
            System.out.println("13. Least Solved Difficulty");
            System.out.println("14. Fastest Solved Problem");
            System.out.println("15. Slowest Solved Problem");
            System.out.println("16. Monthly Coding Hours");
            System.out.println("17. Weekly Coding Hours");
            System.out.println("18. Average Problems Per Day");
            System.out.println("19. Back");
            System.out.println("-----------------------------");
            System.out.println("Enter your choice:");
			
		    statisticsChoice = InputUtils.readInt(scan);
		    scan.nextLine();
		    switch(statisticsChoice) {
		        case 1:
				    ReportManager.successPercentage(problems);
				    break;
			    case 2:
                    String weakestTopic = ReportManager.findWeakestTopic(problems);
                    System.out.println("Weakest Topic: "+weakestTopic);
				    break;
			    case 3:
                    String strongestTopic = ReportManager.findStrongestTopic(problems);
                    System.out.println("Strongest Topic: "+strongestTopic);
				    break;
			    case 4:
				    ReportManager.viewTopicStatistics(problems);
				    break;
			    case 5:
                    String mostPracticedTopic = ReportManager.mostPracticedTopic(problems);
                    System.out.println("Most Practiced Topic:"+ mostPracticedTopic);
				    break;
			    case 6:
                    String leastPracticedTopic = ReportManager.leastPracticedTopic(problems);
                    System.out.println("Least Practiced Topic:"+ leastPracticedTopic);
				    break;
			    case 7:
			        ReportManager.averageSolvingTimeByTopic(problems);
			        break;
			    case 8:
			        double average = ReportManager.overallAverageSolvingTime(problems);
                    System.out.println("========== OVERALL AVERAGE SOLVING TIME ==========");
                    if(average == 0.0){
                        System.out.println("No Problems Solved");
                    } 
                    else{
                        System.out.printf("Overall Average Time: %.2f minutes%n", average);
                    }
                    System.out.println("==================================================");
                    break;
                case 9:
                    int totalCodingTime = ReportManager.totalCodingTime(problems);
                    System.out.println("========== TOTAL CODING TIME ==========");
                    System.out.println("Total Coding Time: " + totalCodingTime + " minutes");
                    System.out.println("==================================================");
                    break;
			    case 10:
			        int solvedProblem = ReportManager.totalIndependentSolved(problems);
                    System.out.println("========== TOTAL INDEPENDENT SOLVES ==========");
                    System.out.println("Total Independent Solves: " + solvedProblem);
                    System.out.println("==============================================");
                    break;
		        case 11:
		            ReportManager.top3MostTimeConsumingProblems(problems);
				    break;
                case 12:
                    ReportManager.mostSolvedDifficulty(problems);
                    break;
                case 13:
                    ReportManager.leastSolvedDifficulty(problems);
                    break;
                case 14:
                    ReportManager.fastestSolvingProblem(problems);
                    break;
                case 15:
                    ReportManager.slowestSolvingProblem(problems);
                    break;
                case 16:
                    ReportManager.monthlyCodingHours(problems);
                    break;
                case 17:
                    ReportManager.weeklyCodingHours(problems);
                    break;
                case 18:
                    ReportManager.averageProblemsPerDay(problems);
                    break;
			    case 19:
			        break;
			    default:
			        System.out.println("Invalid Choice");
		    }
	    } while(statisticsChoice!=19);
    }
    
    public static void exportMenu(Scanner scan, ArrayList<CodingProblem> problems){
        int exportChoice;
        do{
            System.out.println("========== EXPORT & BACKUP ==========");
		    System.out.println("-----------------------------");
		    System.out.println("1. Export Dashboard Report");
		    System.out.println("2. Export CSV");
		    System.out.println("3. Backup Data");
		    System.out.println("4. Restore Backup");
		    System.out.println("5. Back");
		    System.out.println("-----------------------------");
		    System.out.println("Enter your choice:");
		    exportChoice = InputUtils.readInt(scan);
		    scan.nextLine();
		    switch(exportChoice) {
		        case 1:
		            Dashboard.exportDashboardReport(problems);
				    break;
			    case 2:
				    FileManager.exportCSV(problems);
				    break;
			    case 3:
				    FileManager.backupData(problems);
			    	break;
		    	case 4:
			    	FileManager.restoreBackup(problems);
				    break;
			    case 5:
				    break;
			    default:
			        System.out.println("Invalid Choice");
		    }
	    } while(exportChoice!=5);
    }
	
    
    public static void settingsMenu(Scanner scan, ArrayList<CodingProblem> problems){
        int settingsChoice;
        do{
            System.out.println("========== SETTINGS ==========");
            System.out.println("-----------------------------");
            System.out.println("1. Theme (Future)");
            System.out.println("2. Change Data Folder");
            System.out.println("3. Reset All Data");
            System.out.println("4. About");
            System.out.println("5. Version");
            System.out.println("6. Back");
            System.out.println("-----------------------------");
            System.out.println("Enter your choice:");
	        
	        settingsChoice = InputUtils.readInt(scan);
		    scan.nextLine();
	        switch(settingsChoice){
	            case 1:
                    System.out.println("Theme settings are coming in a future version.");
	                break;
                case 2:
                    changeDataFolder(scan);
                    break;
                case 3:
                    resetAllData(scan, problems);
                    break;
                case 4:
                    about();
                    break;
                case 5:
                    version();
                    break;
                case 6:
                    break;
	            default:
	                System.out.println("Invalid Choice");
	        
	        }
        
        }while(settingsChoice!=6);
    }

	public static void changeDataFolder(Scanner scan) {

    	System.out.println("========== CHANGE DATA FOLDER ==========");
    	System.out.println("Enter the new data folder path:");

    	String folder = scan.nextLine().trim();

    	if (folder.isEmpty()) {
        	System.out.println("Data folder path cannot be empty.");
        	return;
    	}

   		if (FileManager.setDataFolder(folder)) {

        	try {
            	FileManager.saveDataFolder();

            	System.out.println("Data folder changed successfully.");
            	System.out.println("Current Data Folder: " + folder);

        	} catch (IOException e) {
            	System.out.println("Data folder changed, but the setting could not be saved.");
        	}

    	} else {
        	System.out.println("Unable to change data folder.");
    	}
	}


	public static void about() {

    	System.out.println("========== ABOUT CODETRACK ==========");
    	System.out.println("CodeTrack - Coding Problem Tracker");
    	System.out.println();
    	System.out.println("Version: 1.0");
    	System.out.println();
   		System.out.println("Description:");
    	System.out.println("A Java-based application for managing,");
    	System.out.println("searching, tracking, and analyzing coding");
    	System.out.println("problems and practice progress.");
    	System.out.println();
    	System.out.println("Features:");
    	System.out.println("- Problem Management");
    	System.out.println("- Search & Filter");
    	System.out.println("- Reports");
    	System.out.println("- Statistics");
    	System.out.println("- Export & Backup");
    	System.out.println("- Data Management");
    	System.out.println();
    	System.out.println("Technology:");
    	System.out.println("Java");
    	System.out.println("File-based Storage");
    	System.out.println();
    	System.out.println("Developed by:");
    	System.out.println("Dhanush J");
    	System.out.println("=====================================");
	}

	public static void version() {
    	System.out.println("========== CODETRACK VERSION ==========");
    	System.out.println("CodeTrack Version: 1.0");
    	System.out.println("=======================================");
	}

	public static void resetAllData(Scanner scan, ArrayList<CodingProblem> problems) {

    	System.out.println("========== RESET ALL DATA ==========");
    	System.out.println("WARNING: This will permanently delete all coding problem data.");
    	System.out.println("Are you sure you want to continue? (Yes/No):");

    	boolean confirm = InputUtils.readYesNo(scan);

    	if (!confirm) {
        	System.out.println("Reset cancelled.");
        	return;
    	}

    	problems.clear();

    	FileManager.resetData();

    	System.out.println("All data has been reset.");
	}


    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        ArrayList<CodingProblem> problems = new ArrayList<>();
    
	   	try {
    		FileManager.loadDataFolder();
    		FileManager.loadProblems(problems);
    		System.out.println("Problems loaded successfully.");
		} 
		catch (IOException e) {
			System.out.println("No previous data found. Starting with an empty list.");
		}
        int mainChoice;
        do {
            System.out.println("========== CODETRACK ==========");
	        System.out.println("---------------------");
	        System.out.println("1. Problem Management");
	        System.out.println("2. Search & Filter");
	        System.out.println("3. Reports");
	        System.out.println("4. Statistics");
	        System.out.println("5. Export & Backup");
	        System.out.println("6. Settings");
	        System.out.println("7. Exit");
	        System.out.println("---------------------");
	        System.out.println("Enter your choice:");
	        mainChoice = InputUtils.readInt(scan);
	        scan.nextLine();
	        switch(mainChoice) {
	        case 1:
		        problemManagementMenu(scan, problems);
		        break;
	        case 2:
		        searchMenu(scan, problems);
		        break;
	        case 3:
		        reportMenu(scan, problems);
		        break;
	        case 4:
		        statisticsMenu(scan, problems);
		        break;
	        case 5:
	            exportMenu(scan, problems);
	            break;
	        case 6:
	            settingsMenu(scan, problems);
	            break;
	        case 7:
	            try{
                    FileManager.saveProblems(problems);
                    System.out.println("Data have been Saved SuccessFully");
                }
                catch(IOException e){
                    System.out.println("Failed to save the data.");
                }   
                break;
            default:
                System.out.println("Invalid Choice");
	        }
            
        } while(mainChoice!=7);
        
    }

}