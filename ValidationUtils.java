public class ValidationUtils {

    public static boolean isValidDifficulty(String difficulty) {
        if (difficulty == null) {
            return false;
        }

        return difficulty.equalsIgnoreCase("Easy")
                || difficulty.equalsIgnoreCase("Medium")
                || difficulty.equalsIgnoreCase("Hard");
    }

    public static boolean isValidYesNo(String input) {
        if (input == null) {
            return false;
        }

        return input.equalsIgnoreCase("Yes")
                || input.equalsIgnoreCase("No");
    }

    public static String normalizeTags(String tags) {
        if (tags == null || tags.equals("N/A")) {
            return "N/A";
        }

        String[] tagArray = tags.split(",");

        for (int i = 0; i < tagArray.length; i++) {
            tagArray[i] = tagArray[i].trim();
        }

        return String.join(", ", tagArray);
    }
}