import java.util.*;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.Month;

public class ReportManager{
    public static void successPercentage(ArrayList<CodingProblem>problems){
        System.out.println("Show Overall Success Percentage based on your learning.....");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        int totalProblems = problems.size();
        int solvedCount = 0;
        for(CodingProblem problem: problems){
            if(problem.isSolvedIndependently()){
                solvedCount++;
            }
        }
        double successpercentage = ((double)solvedCount/totalProblems)*100;
        System.out.println("========== Success Report ==========");
        System.out.println();
        System.out.println("Total problems:" + totalProblems);
        System.out.println("Solved Independently :" + solvedCount);
        System.out.println("Success Percentage :" + successpercentage + "%");
        System.out.println();
        System.out.println("====================================");
    }


    public static String findWeakestTopic(ArrayList<CodingProblem> problems) {

        if (!ProblemManager.hasProblems(problems)) {
            return "";
        }

        HashMap<String, TopicStats> stats = new HashMap<>();

        for (CodingProblem problem : problems) {

            if (!stats.containsKey(problem.getTopic())) {
                TopicStats topicStats = new TopicStats(0, 0, 0);
                stats.put(problem.getTopic(), topicStats);
            }

            TopicStats topicStats = stats.get(problem.getTopic());

            topicStats.incrementTotalProblems();

            if (problem.isSolvedIndependently()) {
                topicStats.incrementSolvedProblems();
            }
        }

        double lowestPercentage = Double.MAX_VALUE;
        String weakestTopic = "";

        for (Map.Entry<String, TopicStats> entry : stats.entrySet()) {

            String topic = entry.getKey();
            TopicStats topicStats = entry.getValue();

            double percentage = ((double) topicStats.getSolvedProblems() / topicStats.getTotalProblems()) * 100;

            if (percentage < lowestPercentage) {
                lowestPercentage = percentage;
                weakestTopic = topic;
            }
        }

        // All topics have 100% success
        if (lowestPercentage == 100.0) {
            return "No weak topic (all topics have 100% success)";
        }

        return weakestTopic;
    }
    
         

    public static String findStrongestTopic(ArrayList<CodingProblem> problems) {

        if (!ProblemManager.hasProblems(problems)) {
            return "";
        }

        HashMap<String, TopicStats> stats = new HashMap<>();

        for (CodingProblem problem : problems) {

            if (!stats.containsKey(problem.getTopic())) {
                TopicStats topicStats = new TopicStats(0, 0, 0);
                stats.put(problem.getTopic(), topicStats);
            }

            TopicStats topicStats = stats.get(problem.getTopic());

            topicStats.incrementTotalProblems();

            if (problem.isSolvedIndependently()) {
                topicStats.incrementSolvedProblems();
            }
        }

        double highestPercentage = -1;
        String strongestTopic = "";

        for (Map.Entry<String, TopicStats> entry : stats.entrySet()) {

            String topic = entry.getKey();
            TopicStats topicStats = entry.getValue();

            double percentage = ((double) topicStats.getSolvedProblems() / topicStats.getTotalProblems()) * 100;

            if (percentage > highestPercentage) {
                highestPercentage = percentage;
                strongestTopic = topic;
            }
        }

        if (highestPercentage == 0.0) {
            return "No strong topic (all topics have 0% success)";
        }

        return strongestTopic;
    }


    public static void viewTopicStatistics(ArrayList<CodingProblem> problems){
        System.out.println("View the Topic Statistics for all Problems");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        HashMap<String, TopicStats> statistics = new HashMap<>();
        for(CodingProblem problem: problems){
            if(!statistics.containsKey(problem.getTopic())){
                TopicStats topicStats= new TopicStats(0,0,0);
                statistics.put(problem.getTopic(),topicStats);
            }
            TopicStats topicStats = statistics.get(problem.getTopic());
            topicStats.incrementTotalProblems();
            
            if(problem.isSolvedIndependently()){
                topicStats.incrementSolvedProblems();
            }
            topicStats.addTime(problem.getTimeTakenToSolve());
        }
        for (Map.Entry<String, TopicStats> entry : statistics.entrySet()) {
            String topic = entry.getKey();
            TopicStats topicStats = entry.getValue();
            int totalProblems = topicStats.getTotalProblems();
            int solvedCount = topicStats.getSolvedProblems();
            int totalTime = topicStats.getTotalTimeTakenToSolve();
            double successPercentage = ((double)solvedCount/totalProblems)*100;
            double average = (double) totalTime / totalProblems;
            System.out.println("========== TOPIC STATISTICS ==========");
            System.out.println("Topic: " + topic);
            System.out.println("Total Problems: " + totalProblems);
            System.out.println("Solved Problems: " + solvedCount);
            System.out.printf("Success Percentage: %.2f%%\n", successPercentage);
            System.out.printf("Average Time: %.2f minutes\n", average);
        }
    
    }


    public static String mostPracticedTopic(ArrayList<CodingProblem> problems){
        String mostPracticedTopic = "";
        if(!ProblemManager.hasProblems(problems)){
            return "";
        }

        HashMap<String, Integer> practice = new HashMap<>();
        for(CodingProblem problem: problems){
            practice.put(problem.getTopic(), practice.getOrDefault(problem.getTopic(), 0) + 1);
        }
        int highestCount = 0;
        for (Map.Entry<String, Integer> entry : practice.entrySet()) {
            if (entry.getValue() > highestCount) {
                mostPracticedTopic = entry.getKey();
                highestCount = entry.getValue(); 
            }
        }
        return mostPracticedTopic;
    }

    public static String leastPracticedTopic(ArrayList<CodingProblem> problems){
        String leastPracticedTopic = "";
        if(!ProblemManager.hasProblems(problems)){
            return "";
        }

        HashMap<String, Integer> practice = new HashMap<>();
        for(CodingProblem problem: problems){
            practice.put(problem.getTopic(), practice.getOrDefault(problem.getTopic(), 0) + 1);
        }
        int lowestCount = Integer.MAX_VALUE;;
        for (Map.Entry<String, Integer> entry : practice.entrySet()) {
            if (entry.getValue() < lowestCount) {
                leastPracticedTopic = entry.getKey();
                lowestCount = entry.getValue(); 
            }
        }
        return leastPracticedTopic;
    }



    public static void averageSolvingTimeByTopic(ArrayList<CodingProblem>problems){
        System.out.println("Average Solving  Time By Topic based on your learning.....");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        HashMap<String, TopicStats> avg = new HashMap<>();
        for(CodingProblem problem: problems){
            if (!avg.containsKey(problem.getTopic())){ 
                TopicStats topicStats = new TopicStats(0, 0, 0);
                avg.put(problem.getTopic(), topicStats);
            }
            TopicStats topicStats = avg.get(problem.getTopic());
            topicStats.incrementTotalProblems();
            if (problem.isSolvedIndependently()) {
                topicStats.incrementSolvedProblems();
                topicStats.addTime(problem.getTimeTakenToSolve());
            }
        }
        for (Map.Entry<String, TopicStats> entry : avg.entrySet()) {
            String topic = entry.getKey();
            TopicStats topicStats = entry.getValue();
            if(topicStats.getSolvedProblems()==0){
                System.out.println("Topic: " + topic + " - No independently solved problems");
            }
            else{
                int totalTime = topicStats.getTotalTimeTakenToSolve();
                int solvedProblems  = topicStats.getSolvedProblems();
                double average = (double) totalTime / solvedProblems;
                System.out.printf("Topic: %s | Average Solving Time: %.2f minutes%n", topic, average);
            }
            
        }
        
    }


    public static double overallAverageSolvingTime(ArrayList<CodingProblem> problems) {
        if (problems.isEmpty()) {
            return 0.0;
        }

        int totalTime = 0;
        int solvedProblems = 0;

        for (CodingProblem problem : problems) {
            if (problem.isSolvedIndependently()) {
                totalTime += problem.getTimeTakenToSolve();
                solvedProblems++;
            }
        }

        if (solvedProblems == 0) {
            return 0.0;
        }

        double average = (double) totalTime / solvedProblems;
        return average;
    }


    public static int totalCodingTime(ArrayList<CodingProblem>problems){
        int totalTime = 0;
        if(!ProblemManager.hasProblems(problems)){
            return 0;
        }

        for(CodingProblem problem: problems){
            if(problem.isSolvedIndependently()){
                totalTime = totalTime+problem.getTimeTakenToSolve();
            }      
        }
        return totalTime;
    }

    public static int totalIndependentSolved(ArrayList<CodingProblem>problems){
        int independentSolvedCount = 0;
        if(!ProblemManager.hasProblems(problems)){
            return 0;
        }
        
        for(CodingProblem problem: problems){
            if(problem.isSolvedIndependently()){
                independentSolvedCount++;
            }
        } 
        return independentSolvedCount;
    }


    public static void top3MostTimeConsumingProblems(ArrayList<CodingProblem> problems) {
        ArrayList<CodingProblem> sortedProblems = new ArrayList<>(problems);

        Collections.sort(sortedProblems, (p1, p2) -> Integer.compare(p2.getTimeTakenToSolve(), p1.getTimeTakenToSolve()));
        for(int i = 0; i < Math.min(3, sortedProblems.size()); i++){
            CodingProblem problem = sortedProblems.get(i);
            
            System.out.println("Id: " + problem.getId());
            System.out.println("Question :" + problem.getQuestion());
            System.out.println("Topic: " + problem.getTopic());
            System.out.println("Time Taken to solve:" + problem.getTimeTakenToSolve());
            System.out.println();
            System.out.println("------------------------");
        }

            
    }

    public static void mostSolvedDifficulty(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return ;
        }
        int easyCount = 0;
        int mediumCount = 0;
        int hardCount = 0;
        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }
            if (problem.getDifficulty().equalsIgnoreCase("Easy")) {
                easyCount++;
            }
            else if (problem.getDifficulty().equalsIgnoreCase("Medium")) {
                mediumCount++;
            }
            else if (problem.getDifficulty().equalsIgnoreCase("Hard")) {
                hardCount++;
            }
        }
        int maxCount = Math.max(easyCount, Math.max(mediumCount, hardCount));
        
        StringBuilder result = new StringBuilder();
        
        if (maxCount == 0) {
            System.out.println("No solved problems found.");
            return;
        }

        if (easyCount == maxCount) {
            result.append("Easy");
        }

        if (mediumCount == maxCount) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append("Medium");
        }

        if (hardCount == maxCount) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append("Hard");
        }
        
        System.out.println("Most Solved Difficulty: " + result);

    }

    public static void leastSolvedDifficulty(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return ;
        }
        
        
        int easyCount = 0;
        int mediumCount = 0;
        int hardCount = 0;
        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }
            if (problem.getDifficulty().equalsIgnoreCase("Easy")) {
                easyCount++;
            }
            else if (problem.getDifficulty().equalsIgnoreCase("Medium")) {
                mediumCount++;
            }
            else if (problem.getDifficulty().equalsIgnoreCase("Hard")) {
                hardCount++;
            }
        }
    
        int minCount = Math.min(easyCount, Math.min(mediumCount, hardCount));
        
        StringBuilder result = new StringBuilder();
        
        if (easyCount == 0 && mediumCount == 0 && hardCount == 0) {
            System.out.println("No solved problems found.");
            return;
        }

        if (easyCount == minCount) {
            result.append("Easy");
        }

        if (mediumCount == minCount) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append("Medium");
        }

        if (hardCount == minCount) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append("Hard");
        }
        
        System.out.println("Least Solved Difficulty: " + result);
    
    }


    public static void fastestSolvingProblem(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return ;
        }
    
    
        int fastestTime = Integer.MAX_VALUE;
    
        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            if (problem.getTimeTakenToSolve() < fastestTime) {
                fastestTime = problem.getTimeTakenToSolve();
            }

    
        }
        if (fastestTime == Integer.MAX_VALUE) {
            System.out.println("No solved problems found.");
            return;
        }
    
        System.out.println("========== FASTEST SOLVED PROBLEM ==========");
        System.out.println("Fastest Solving Time: " + fastestTime + " minutes");
    
        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            if (problem.getTimeTakenToSolve() == fastestTime) {
                ProblemManager.displayProblem(problem);
            }
        }
    
    
    }

    public static void slowestSolvingProblem(ArrayList<CodingProblem> problems){
        if(!ProblemManager.hasProblems(problems)){
            return ;
        }
    
    
        int slowestTime = Integer.MIN_VALUE;
    
        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            if (problem.getTimeTakenToSolve() > slowestTime) {
                slowestTime = problem.getTimeTakenToSolve();
            }

    
        }
        if (slowestTime == Integer.MIN_VALUE) {
            System.out.println("No solved problems found.");
            return;
        }
    
        System.out.println("========== SLOWEST SOLVED PROBLEM ==========");
        System.out.println("Slowest Solving Time: " + slowestTime + " minutes");
    
        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            if (problem.getTimeTakenToSolve() == slowestTime) {
                ProblemManager.displayProblem(problem);
            }
        }   
    
    
    }

    public static void monthlyCodingHours(ArrayList<CodingProblem> problems) {
        if (!ProblemManager.hasProblems(problems)) {
            return;
        }

        LocalDate today = LocalDate.now();
        int currentMonth = today.getMonthValue();
        int currentYear = today.getYear();

        int totalMinutes = 0;

        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }   

            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());

            if (solvedDate != null && solvedDate.getMonthValue() == currentMonth && solvedDate.getYear() == currentYear) {
                totalMinutes += problem.getTimeTakenToSolve();
            }
        }

        double totalHours = totalMinutes / 60.0;

        System.out.println("========== MONTHLY CODING HOURS ==========");
        System.out.println("Current Month: " + today.getMonth() + " " + currentYear);
        System.out.printf("Total Coding Time: %.2f hours%n", totalHours);
        System.out.println("==========================================");
    }

    public static void weeklyCodingHours(ArrayList<CodingProblem> problems){
        if (!ProblemManager.hasProblems(problems)) {
            return;
        }
    
        LocalDate today = LocalDate.now();
        LocalDate startOfWeek =today.with(DayOfWeek.MONDAY);
        LocalDate endOfWeek =today.with(DayOfWeek.SUNDAY);
    
        int totalMinutes = 0;

        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());

            if (solvedDate != null && !solvedDate.isBefore(startOfWeek) && !solvedDate.isAfter(endOfWeek)) {
                totalMinutes += problem.getTimeTakenToSolve();
            }
        }
        double totalHours = totalMinutes / 60.0;
    
        System.out.println("========== WEEKLY CODING HOURS ==========");
        System.out.println("Current Week: " + startOfWeek + " to " + endOfWeek);
        System.out.printf("Total Coding Time: %.2f hours%n", totalHours);
        System.out.println("==========================================");
    }


    public static void averageProblemsPerDay(ArrayList<CodingProblem> problems){
        if (!ProblemManager.hasProblems(problems)) {
            return;
        }
    
        HashSet<LocalDate> solvedDates = new HashSet<>();
    
        int solvedProblems = 0;

        for (CodingProblem problem : problems) {
            if (problem.getDateSolved().equals("N/A")) {
                continue;
            }

            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());

            if (solvedDate != null) {
                solvedProblems++;
                solvedDates.add(solvedDate);
            }
        }
    
        if (solvedProblems == 0) {
            System.out.println("No solved problems found.");
            return;
        }
    
        double averageProblemsPerDay = (double) solvedProblems / solvedDates.size();
    
        System.out.println("========== AVERAGE PROBLEMS PER DAY ==========");
        System.out.println("Total Solved Problems: "+ solvedProblems);
        System.out.println("Active Solving Days: " + solvedDates.size());
        System.out.printf("Average Problems Per Day: %.2f%n", averageProblemsPerDay);
        System.out.println("==============================================");
    }


    public static void weeklyProgressReport(ArrayList<CodingProblem>problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
        LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);
        int problemsAttempted = 0;
        int solvedProblems = 0;
        int totalTime = 0;
        ArrayList<CodingProblem> weeklyProblems = new ArrayList<>();
        for(CodingProblem problem : problems){
            if(problem.getDateSolved().equals("N/A")){
                continue;
            }
            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());
            if(solvedDate != null && !solvedDate.isBefore(startOfWeek) && !solvedDate.isAfter(endOfWeek)){
                weeklyProblems.add(problem);
                problemsAttempted++;
                
                if(problem.isSolvedIndependently()){
                    solvedProblems++;
                    totalTime += problem.getTimeTakenToSolve();
                }
            }
        }
        if(weeklyProblems.isEmpty()){
            System.out.println("No coding activity found for this week.");
            return;
        }
        int pendingProblems = problemsAttempted - solvedProblems;
        
        double successPercentage = 0.0;
        if(problemsAttempted != 0){
            successPercentage = (double) solvedProblems * 100 / problemsAttempted;
        }
        
        double averageTime = 0.0;
        if(solvedProblems != 0){
            averageTime = (double) totalTime / solvedProblems;
        }
        
        String weakestTopic = findWeakestTopic(weeklyProblems);
        String strongestTopic = findStrongestTopic(weeklyProblems);
        System.out.println("========== WEEKLY PROGRESS REPORT ==========");
        System.out.println("Week: " + startOfWeek + " to " + endOfWeek);
        System.out.println("Problems Attempted: " + problemsAttempted);
        System.out.println("Solved Problems: " + solvedProblems);
        System.out.println("Pending Problems: " + pendingProblems);
        System.out.printf("Success Percentage: %.2f%%%n", successPercentage);
        System.out.printf("Average Time: %.2f minutes%n", averageTime);
        System.out.println("Weakest Topic: " + weakestTopic);
        System.out.println("Strongest Topic: " + strongestTopic);
        System.out.println("============================================");
       
    }

    public static void monthlyProgressReport(ArrayList<CodingProblem>problems){
        if(!ProblemManager.hasProblems(problems)){
            return;
        }
        
        LocalDate today = LocalDate.now();
        Month monthEnum = today.getMonth(); 
        int problemsAttempted = 0;
        int solvedProblems = 0;
        int totalTime = 0;
        ArrayList<CodingProblem> monthlyProblems = new ArrayList<>();
        for(CodingProblem problem : problems){
            if(problem.getDateSolved().equals("N/A")){
                continue;
            }
            LocalDate solvedDate = FileManager.readDate(problem.getDateSolved());
            if(solvedDate != null && solvedDate.getMonth() == monthEnum && solvedDate.getYear() == today.getYear()){
                monthlyProblems.add(problem);
                problemsAttempted++;
                
                if(problem.isSolvedIndependently()){
                    solvedProblems++;
                    totalTime += problem.getTimeTakenToSolve();
                }
            }
        }
        if(monthlyProblems.isEmpty()){
            System.out.println("No coding activity found for this month.");
            return;
        }
            
        int pendingProblems = problemsAttempted - solvedProblems;
        
        double successPercentage = 0.0;
        if(problemsAttempted != 0){
            successPercentage = (double) solvedProblems * 100 / problemsAttempted;
        }
    
        
        String mostPracticedTopic = mostPracticedTopic(monthlyProblems);

        System.out.println("========== MONTHLY PROGRESS REPORT ==========");
        System.out.println("Month: " + monthEnum);
        System.out.println("Problems Attempted: " + problemsAttempted);
        System.out.println("Solved Problems: " + solvedProblems);
        System.out.println("Pending Problems: " + pendingProblems);
        System.out.printf("Success Percentage: %.2f%%%n", successPercentage);
        System.out.println("Most Practiced Topic: " + mostPracticedTopic);
        System.out.println("Total Coding Time: " + totalTime + " minutes");
        System.out.println("============================================");
       
    }



    public static void recentFiveSolvedProblems(ArrayList<CodingProblem> problems) {
        int solvedCount = 0;
        for(int i= problems.size() - 1;i>=0;i--){
            CodingProblem problem = problems.get(i);
    
            if(problem.isSolvedIndependently()){
                System.out.println("-------------------------");
                System.out.println("Id: " + problem.getId());
                System.out.println("Question: " + problem.getQuestion());
                System.out.println("Topic: " + problem.getTopic());
                System.out.println("Difficulty: " + problem.getDifficulty());
                System.out.println("Time Taken to solve: " + problem.getTimeTakenToSolve());
                System.out.println("-------------------------");
                solvedCount++;
        
                if(solvedCount == 5) {
                    break;
                }
            }
    
        }
    }

    public static void difficultySummary(ArrayList<CodingProblem>problems){
        System.out.println("========== DIFFICULTY SUMMARY ==========");
        if(!ProblemManager.hasProblems(problems)){
            return;
        }

        int easyCount = 0;
        int mediumCount = 0;
        int hardCount = 0;
        int invalidCount = 0;
        for(CodingProblem problem: problems){
            if(problem.getDifficulty().equalsIgnoreCase("Easy")){
                easyCount++;
            }
            else if(problem.getDifficulty().equalsIgnoreCase("Medium")){
                mediumCount++;
            }   
            else if(problem.getDifficulty().equalsIgnoreCase("Hard")){
                hardCount++;
            }
            else{
                invalidCount++;
            }
        }
        System.out.println("Easy Problems:" + easyCount);
        System.out.println("Medium Problems:" + mediumCount);
        System.out.println("Hard Problems:" + hardCount);
        System.out.println("Invalid Difficulty Record:" + invalidCount);
        System.out.println("========================================");
    }
}
