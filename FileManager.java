import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.FileNotFoundException;

public class FileManager{
    private static final String DATA_FILE = "coding_problems.txt";
    private static final String BACKUP_FILE = "CodeTrackBackup.txt";
    private static final String CSV_FILE = "CodeTrackData.csv";
    private static final String DASHBOARD_FILE = "DashboardReport.txt";
    private static final String SETTINGS_FILE = "codetrack_settings.txt";

    private static String dataFolder = ".";


   public static boolean setDataFolder(String folder) {

        File directory = new File(folder);

        if (!directory.exists()) {
            if (!directory.mkdirs()) {
                return false;
            }
        }

        if (!directory.isDirectory()) {
            return false;
        }

        dataFolder = folder;
        return true;
    }

    public static String getDataFilePath() {
        return new File(dataFolder, DATA_FILE).getPath();
    }



    public static void saveDataFolder() throws IOException {
        try (FileWriter writer = new FileWriter(SETTINGS_FILE)) {
            writer.write(dataFolder);
        }
    }

    public static void loadDataFolder() throws IOException {
        File settingsFile = new File(SETTINGS_FILE);

        if (!settingsFile.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(settingsFile)) {
            if (scanner.hasNextLine()) {
                String folder = scanner.nextLine().trim();

                if (!folder.isEmpty()) {
                    File directory = new File(folder);

                    if (directory.exists() && directory.isDirectory()) {
                        dataFolder = folder;
                    }
                }
            }
        }
    }


    public static void saveToFile(String filename, ArrayList<CodingProblem> problems) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            for (CodingProblem problem : problems) {
                writer.write(convertProblemToLine(problem));
                writer.write("\n");
            }
        }
    }

    public static ArrayList<CodingProblem> loadFromFile(String filename) throws IOException {
        ArrayList<CodingProblem> loadedProblems = new ArrayList<>();

        File file = new File(filename);

        if (!file.exists()) {
            throw new FileNotFoundException("Data file not found.");
        }

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                CodingProblem problem = parseProblem(line);

                if (problem != null) {
                    loadedProblems.add(problem);
                }
                else {
                    System.out.println("Invalid record found. Loading stopped.");
                    break;
                }
            }
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid data found. Loading stopped.");
        }

        return loadedProblems;
    }


    public static void saveProblems(ArrayList<CodingProblem> problems) throws IOException {
        saveToFile(getDataFilePath(), problems);
    }



   public static void loadProblems(ArrayList<CodingProblem> problems) throws IOException {
        ArrayList<CodingProblem> loadedProblems = loadFromFile(getDataFilePath());
        problems.addAll(loadedProblems);
    }

    public static void resetData() {

        File file = new File(getDataFilePath());

        if (file.exists()) {
            if (file.delete()) {
                System.out.println("All coding problem data has been reset successfully.");
            } else {
                System.out.println("Unable to reset data.");
            }
        } else {
            System.out.println("No data file found. Nothing to reset.");
        }
    }
    

    public static void backupData(ArrayList<CodingProblem> problems) {
        if (problems.isEmpty()) {
            System.out.println("No coding problems found.");
            return;
        }

        try {
            saveToFile(BACKUP_FILE, problems);
            System.out.println("Backup created successfully.");
        }
        catch (IOException e) {
            System.out.println("Error creating backup.");
        }
    }


    public static void restoreBackup(ArrayList<CodingProblem> problems) {
        File backupFile = new File(BACKUP_FILE);

        if (!backupFile.exists()) {
            System.out.println("Backup file not found.");
            return;
        }

        try {
            ArrayList<CodingProblem> restoredProblems = loadFromFile(BACKUP_FILE);

            problems.clear();
            problems.addAll(restoredProblems);

            System.out.println("Backup restored successfully.");
        }
        catch (IOException e) {
            System.out.println("Error restoring backup.");
        }
    }

    public static CodingProblem parseProblem(String line) {
        String[] data = line.split("(?<!\\\\)\\|", -1);
        if(data.length != 11){
            return null;
        }

        int id = Integer.parseInt(data[0]);
        String question = data[1].replace("\\|", "|").replace("\\\\", "\\");
        String topic = data[2].replace("\\|", "|").replace("\\\\", "\\");
        String difficulty = data[3].replace("\\|", "|").replace("\\\\", "\\");
        boolean solvedIndependently = Boolean.parseBoolean(data[4]);
        String dateSolved = data[5];
        int timeTakenToSolve = Integer.parseInt(data[6]);
        boolean favorite = Boolean.parseBoolean(data[7]);
        String notes = data[8].replace("\\|", "|").replace("\\\\", "\\");
        String tags = data[9].replace("\\|", "|").replace("\\\\", "\\");
        boolean revision = Boolean.parseBoolean(data[10]);
            

        return new CodingProblem(id, question, topic, difficulty, solvedIndependently, dateSolved, timeTakenToSolve, favorite, notes, tags, revision);
    }

    public static String convertProblemToLine(CodingProblem problem){
        return problem.getId()+"|"+ escapeField(problem.getQuestion())+"|"+ escapeField(problem.getTopic())+"|"+ escapeField(problem.getDifficulty())+"|"+ problem.isSolvedIndependently()+"|"+ problem.getDateSolved()+"|"+ problem.getTimeTakenToSolve()+"|"+ problem.isFavorite()+"|"+ escapeField(problem.getNotes())+"|"+ escapeField(problem.getTags())+"|"+ problem.isRevision();
    }

    public static String escapeField(String text){
        if(text == null){
            return "";
        }
        return text.replace("\\", "\\\\").replace("|", "\\|");
    }

    public static String escapeCSV(String text){
        if(text == null){
            return "";
        }

        return "\"" + text.replace("\"", "\"\"") + "\"";
    }

    public static void exportCSV(ArrayList<CodingProblem> problems){
        if (problems.isEmpty()) {
            System.out.println("No coding problems found.");
            return;
        }
        try(FileWriter writer = new FileWriter(CSV_FILE)){
            writer.write("Id,Question,Topic,Difficulty,Solved,DateSolved,TimeTaken,Favorite,Notes,Tags,Revision\n");
            for(CodingProblem problem : problems){
                writer.write(problem.getId() + "," + escapeCSV(problem.getQuestion()) + "," + escapeCSV(problem.getTopic()) + "," + escapeCSV(problem.getDifficulty()) + "," + problem.isSolvedIndependently() + "," + problem.getDateSolved() + "," + problem.getTimeTakenToSolve() + "," + problem.isFavorite() + "," + escapeCSV(problem.getNotes()) + "," + escapeCSV(problem.getTags()) + "," + problem.isRevision() + "\n");
            }
            System.out.println("CSV file exported successfully.");
        }
        catch(IOException e){
            System.out.println("Error exporting CSV file.");
        }
        
    }
    public static LocalDate readDate(String date) {
        if (date.equals("N/A")) {
            return null;
        }

        try {
            return LocalDate.parse(date);
        }
        catch (DateTimeParseException e) {
            System.out.println("Invalid date found.");
            return null;
        }
    }
    public static void saveTextToFile(String filename, String content) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(content);
        }
    }


}
