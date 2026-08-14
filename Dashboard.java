import java.util.*;
import java.time.LocalDate;
import java.io.IOException;

public class Dashboard{
    public static void practiceDashboard(ArrayList<CodingProblem>problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        int totalProblems = problems.size();
        int solvedProblem = ReportManager.totalIndependentSolved(problems);
        int pendingProblems = totalProblems - solvedProblem;
        double successPercentage = 0.0;
        if(totalProblems!=0){
            successPercentage = (double)solvedProblem*100/totalProblems;
        }
        String weakestTopic = ReportManager.findWeakestTopic(problems);
        String strongestTopic = ReportManager.findStrongestTopic(problems);
        String mostPracticedTopic = ReportManager.mostPracticedTopic(problems);
        String leastPracticedTopic = ReportManager.leastPracticedTopic(problems);
        double averagetime = ReportManager.overallAverageSolvingTime(problems);
        int totalCodingTime = ReportManager.totalCodingTime(problems);
        int currentStreak = getCurrentStreak(problems);
        int longestStreak = getLongestStreak(problems);
    
        System.out.println("============== DASHBOARD ==============");
        System.out.println("Total Problems:" + totalProblems);
        System.out.println("Solved Problem:" + solvedProblem);
        System.out.println("Pending Problems:" + pendingProblems);
        System.out.printf("Success Percentage: %.2f%%%n", successPercentage);
        System.out.println("Weakest Topic:" + weakestTopic);
        System.out.println("Strongest Topic:" + strongestTopic);
        System.out.println("Most Practiced Topic:" + mostPracticedTopic);
        System.out.println("Least Practiced Topic:" + leastPracticedTopic);
        System.out.printf("Overall Average Time: %.2f minutes%n", averagetime);
        System.out.println("Total Coding Time: " + totalCodingTime + " minutes");
        System.out.println("Current Active Streak: " + currentStreak + " days");
        System.out.println("Longest Streak: " + longestStreak + " days");
        System.out.println("==================================================");
    }

    public static void dailyCodingStreak(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        ArrayList<LocalDate> solvedDates = new ArrayList<>();
        for(CodingProblem problem : problems){
            if(problem.getDateSolved().equals("N/A")){
                continue;
            }

            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());

            if (solvedDate != null) {
                solvedDates.add(solvedDate);
            }

        }   
        Collections.sort(solvedDates);
        if(solvedDates.isEmpty()){
            System.out.println("No solved problems found.");
            return;
        }
        int currentStreak = 1;
        int longestStreak = 1;
        LocalDate lastPractice = solvedDates.get(solvedDates.size() - 1);
        for(int i = 1; i < solvedDates.size(); i++){
            LocalDate previousDate = solvedDates.get(i - 1);
            LocalDate currentDate = solvedDates.get(i);
            if(currentDate.equals(previousDate)){
                continue;
            }
            else if(currentDate.equals(previousDate.plusDays(1))){
                currentStreak++;

                if(currentStreak > longestStreak){
                    longestStreak = currentStreak;
                }
            }
            else{
                currentStreak = 1;
            }
        }
        if(lastPractice.isBefore(LocalDate.now().minusDays(1))){
            currentStreak = 0;
        }
        
        System.out.println("========== DAILY CODING STREAK ==========");
        System.out.println("Current Active Streak: " + currentStreak + " days");
        System.out.println("Longest Streak: " + longestStreak + " days");
        System.out.println("Last Practice: " + lastPractice);
        System.out.println("=========================================");
    }


    public static int getCurrentStreak(ArrayList<CodingProblem> problems) {
        ArrayList<LocalDate> solvedDates = new ArrayList<>();

        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());

            if (solvedDate != null) {
                solvedDates.add(solvedDate);
            }
        }

        Collections.sort(solvedDates);
        if (solvedDates.isEmpty()) {
            return 0;
        }
        int currentStreak = 1;
        LocalDate lastPractice = solvedDates.get(solvedDates.size() - 1);

        for (int i = 1; i < solvedDates.size(); i++) {
            LocalDate previousDate = solvedDates.get(i - 1);
            LocalDate currentDate = solvedDates.get(i);

            if (currentDate.equals(previousDate)) {
                continue;
            }
            else if (currentDate.equals(previousDate.plusDays(1))) {
                currentStreak++;
            }
            else {
                currentStreak = 1;
            }
        }

        if (lastPractice.isBefore(LocalDate.now().minusDays(1))) {
            currentStreak = 0;
        }

        return currentStreak;
    }


    public static int getLongestStreak(ArrayList<CodingProblem> problems) {

        ArrayList<LocalDate> solvedDates = new ArrayList<>();

        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());

            if (solvedDate != null) {
                solvedDates.add(solvedDate);
            }
        }

        Collections.sort(solvedDates);

        if (solvedDates.isEmpty()) {
            return 0;
        }

        int currentStreak = 1;
        int longestStreak = 1;

        for (int i = 1; i < solvedDates.size(); i++) {
            LocalDate previousDate = solvedDates.get(i - 1);
            LocalDate currentDate = solvedDates.get(i);

            if (currentDate.equals(previousDate)) {
                continue;
            }
            else if (currentDate.equals(previousDate.plusDays(1))) {
                currentStreak++;

                if (currentStreak > longestStreak) {
                    longestStreak = currentStreak;
                }
            }
            else {
                currentStreak = 1;
            }
        }
        return longestStreak;
    }


    public static void exportDashboardReport(ArrayList<CodingProblem> problems){

        int totalProblems = problems.size();
        int solvedProblem = ReportManager.totalIndependentSolved(problems);
        int pendingProblems = totalProblems - solvedProblem;
        double successPercentage = 0.0;
        if(totalProblems!=0){
            successPercentage = (double)solvedProblem*100/totalProblems;
        }
        String weakestTopic = ReportManager.findWeakestTopic(problems);
        String strongestTopic = ReportManager.findStrongestTopic(problems);
        String mostPracticedTopic = ReportManager.mostPracticedTopic(problems);
        String leastPracticedTopic = ReportManager.leastPracticedTopic(problems);
        double averagetime = ReportManager.overallAverageSolvingTime(problems);
        int totalCodingTime = ReportManager.totalCodingTime(problems);
        StringBuilder report = new StringBuilder();

        report.append("============== DASHBOARD ==============\n");
        report.append("Total Problems: ").append(totalProblems).append("\n");
        report.append("Solved Problems: ").append(solvedProblem).append("\n");
        report.append("Pending Problems: ").append(pendingProblems).append("\n");
        report.append(String.format("Success Percentage: %.2f%%%n", successPercentage));
        report.append("Weakest Topic: ").append(weakestTopic).append("\n");
        report.append("Strongest Topic: ").append(strongestTopic).append("\n");
        report.append("Most Practiced Topic: ").append(mostPracticedTopic).append("\n");
        report.append("Least Practiced Topic: ").append(leastPracticedTopic).append("\n");
        report.append(String.format("Overall Average Time: %.2f minutes%n", averagetime));
        report.append("Total Coding Time: ").append(totalCodingTime).append(" minutes\n");
        report.append("==================================================");
        try {
            FileManager.saveTextToFile("DashboardReport.txt", report.toString());
            System.out.println("Dashboard report exported successfully.");
        }
        catch (IOException e) {
        System.out.println("Error creating the report.");
        }
    
    }

}



    

