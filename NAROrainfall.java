import java.util.Random;

public class NAROrainfall {
    public static void main(String[] args) {

        // Generate 30 random daily rainfall readings
        Random random = new Random();
        double[] rainfall = new double[30];

        System.out.println("===== DAILY RAINFALL =====");
        for (int i = 0; i < 30; i++) {
            // Random value between 0 and 60 mm
            rainfall[i] = random.nextInt(61);
            System.out.println("Day " + (i + 1) +
                             ": " + rainfall[i] + " mm");
        }

        // Calculate total and average
        double total = 0;
        for (int i = 0; i < 30; i++) {
            total += rainfall[i];
        }
        double average = total / 30;

        // Count wet days (rainfall > 30mm)
        int wetDays = 0;
        for (int i = 0; i < 30; i++) {
            if (rainfall[i] > 30) {
                wetDays++;
            }
        }

        // Display results
        System.out.println("\n===== MONTHLY SUMMARY =====");
        System.out.println("Total Rainfall  : " +
            String.format("%.2f", total) + " mm");
        System.out.println("Average Rainfall: " +
            String.format("%.2f", average) + " mm");
        System.out.println("Wet Days (>30mm): " + 
            wetDays);

        // Classify the month
        System.out.println("\n===== CLASSIFICATION =====");
        if (total <= 300) {
            System.out.println(
                "Month Classification: DRY");
            System.out.println(
                "Warning: Low rainfall detected. " +
                "Farmers advised to irrigate.");
        } else if (total > 300 && total <= 600) {
            System.out.println(
                "Month Classification: NORMAL");
            System.out.println(
                "Conditions are suitable for " +
                "maize growth.");
        } else {
            System.out.println(
                "Month Classification: FLOOD RISK");
            System.out.println(
                "Warning: High rainfall detected. " +
                "Farmers advised to prepare drainage.");
        }
    }
}