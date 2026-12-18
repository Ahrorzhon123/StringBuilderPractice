import java.util.Scanner;

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int count = 3;

        String[] names = new String[count];
        int[] ages = new int[count];
        int[] grades = new int[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            names[i] = sc.nextLine().trim();

            ages[i] = readInt(sc, "Enter age for " + names[i] + ": ");
            grades[i] = readGrade(sc, "Enter grade (0-100) for " + names[i] + ": ");
        }

        int sum = 0;
        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");

        for (int i = 0; i < count; i++) {
            sum += grades[i];
            report.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(grades[i])
                    .append("\n");
        }

        double average = (double) sum / count;
        report.append("\nAverage grade: ")
                .append(String.format("%.2f", average));

        String output = report.toString();
        System.out.println(output);
    }

    private static int readGrade(Scanner sc, String prompt) {
        while (true) {
            int grade = readInt(sc, prompt);
            if (grade >= 0 && grade <= 100) {
                return grade;
            }
            System.out.println("Invalid grade. Enter a value between 0 and 100.");
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }
            System.out.println("Please enter a valid integer.");
            sc.nextLine();
        }
    }
}