import java.util.Scanner;

public class CODSOFT_TASKNO2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int subjects = readInt(sc, "Enter number of subjects: ", 1, 20);
        int[] marks = new int[subjects];
        int total = 0;

        for (int i = 0; i < subjects; i++) {
            marks[i] = readInt(sc, "Marks for Subject " + (i + 1) + " (0-100): ", 0, 100);
            total += marks[i];
        }

        double average = (double) total / subjects;
        String grade = getGrade(average);

        System.out.println("\n--- Result ---");
        System.out.println("Total Marks: " + total + " / " + (subjects * 100));
        System.out.printf("Average Percentage: %.2f%%%n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }

    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.println("Please enter a value between " + min + " and " + max + ".");
            } else {
                System.out.println("Invalid input. Enter a whole number.");
                sc.next();
            }
        }
    }

    private static String getGrade(double avg) {
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }
}