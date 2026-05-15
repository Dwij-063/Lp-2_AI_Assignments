
import java.util.*;

class Assign6_HospitalExpertSystem 
{

    static Scanner sc = new Scanner(System.in);

    static int getScore(String ans, int weight) 
    {
        return ans.equalsIgnoreCase("yes") ? weight : 0;
    }

    // 🔹 GENERAL MEDICINE
    static void general() 
    {
        int score = 0;

        System.out.println("\n--- General Medicine ---");

        System.out.print("Fever? ");
        score += getScore(sc.next(), 2);

        System.out.print("Cough? ");
        score += getScore(sc.next(), 2);

        System.out.print("Body weakness? ");
        score += getScore(sc.next(), 1);

        result(score, "General Medicine");
    }

    // 🔹 CARDIOLOGY
    static void cardio() {
        int score = 0;

        System.out.println("\n--- Cardiology ---");

        System.out.print("Chest pain? ");
        score += getScore(sc.next(), 5);

        System.out.print("Breathing difficulty? ");
        score += getScore(sc.next(), 4);

        System.out.print("Irregular heartbeat? ");
        score += getScore(sc.next(), 3);

        result(score, "Cardiology");
    }

    // 🔹 NEUROLOGY
    static void neuro() {
        int score = 0;

        System.out.println("\n--- Neurology ---");

        System.out.print("Severe headache? ");
        score += getScore(sc.next(), 3);

        System.out.print("Dizziness? ");
        score += getScore(sc.next(), 2);

        System.out.print("Memory issues? ");
        score += getScore(sc.next(), 3);

        result(score, "Neurology");
    }

    // 🔹 GASTRO
    static void gastro() {
        int score = 0;

        System.out.println("\n--- Gastroenterology ---");

        System.out.print("Stomach pain? ");
        score += getScore(sc.next(), 4);

        System.out.print("Nausea? ");
        score += getScore(sc.next(), 2);

        System.out.print("Acidity? ");
        score += getScore(sc.next(), 2);

        result(score, "Gastroenterology");
    }

    // 🔹 FINAL RESULT
    static void result(int score, String dept) 
    {

        System.out.println("\nTotal Score: " + score);

        String severity;

        if (score >= 8)
            severity = "Critical 🚨";
        else if (score >= 5)
            severity = "Moderate ⚠️";
        else if (score >= 2)
            severity = "Mild 🙂";
        else
            severity = "Normal ✅";

        System.out.println("Severity: " + severity);
        System.out.println("Recommended Department: " + dept);

        System.out.println("\nAdvice:");
        System.out.println("- Take rest");
        System.out.println("- Drink fluids");
        System.out.println("- Visit doctor if needed");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HOSPITAL EXPERT SYSTEM =====");
            System.out.println("1. General Medicine");
            System.out.println("2. Cardiology");
            System.out.println("3. Neurology");
            System.out.println("4. Gastroenterology");
            System.out.println("5. Exit");

            System.out.print("Select Department: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: general(); break;
                case 2: cardio(); break;
                case 3: neuro(); break;
                case 4: gastro(); break;
                case 5: System.out.println("Stay Healthy 😊"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}