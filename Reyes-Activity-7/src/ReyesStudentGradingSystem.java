import java.util.Scanner;

public class ReyesStudentGradingSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menuChoice;

        do {
            // Display Menu
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Start Student Grading System");
            System.out.println("2 - Exit");
            System.out.print("Enter your choice: ");
            menuChoice = input.nextInt();

            switch (menuChoice) {
                case 1:
                    startGradingSystem(input);
                    break;
                case 2:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1 or 2.");
            }
        } while (menuChoice != 2);

        input.close();
    }

    public static void startGradingSystem(Scanner input) {
        input.nextLine();

        // Input student information
        System.out.print("Enter Student No.: ");
        String studentNo = input.nextLine();

        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        System.out.print("Enter Subject: ");
        String subject = input.nextLine();

        // Grade inputs
        double[] grades = new double[4];
        String[] gradePeriods = {"Prelim", "Midterm", "Pre-final", "Final"};
        int completedGrades = 0;

        for (int i = 0; i < grades.length; i++) {
            System.out.print("Enter " + gradePeriods[i] + " Grade: ");
            grades[i] = input.nextDouble();

            if (grades[i] > 0) {
                completedGrades++;
            }
        }

        // Compute results
        double highest = findHighest(grades);
        double lowest = findLowest(grades);
        double average = computeAverage(grades);
        double collegeRating = convertToCollegeRating(average);
        String finalRemarks = getFinalRemarks(average);
        String completionRemarks = getCompletionRemarks(completedGrades);

        // Display Results
        System.out.println("\n===== RESULT =====");
        System.out.println("Student No.: " + studentNo);
        System.out.println("Student Name: " + studentName);
        System.out.println("Subject: " + subject);
        System.out.println("Academic Grading Period Completed: " + completedGrades);
        System.out.println("Remarks: " + completionRemarks);
        System.out.printf("Highest Grade: %.1f\n", highest);
        System.out.printf("Lowest Grade: %.1f\n", lowest);
        System.out.printf("General Average: %.2f\n", average);
        System.out.printf("College Rating: %.2f\n", collegeRating);
        System.out.println("Remarks: " + finalRemarks);
    }

    public static double findHighest(double[] grades) {
        double highest = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > highest) {
                highest = grades[i];
            }
        }
        return highest;
    }

    public static double findLowest(double[] grades) {
        double lowest = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] < lowest && grades[i] > 0) {
                lowest = grades[i];
            }
        }
        return lowest;
    }

    public static double computeAverage(double[] grades) {
        double sum = 0;
        int count = 0;

        for (int i = 0; i < grades.length; i++) {
            if (grades[i] > 0) {
                sum += grades[i];
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    public static String getCompletionRemarks(int completedGrades) {
        switch (completedGrades) {
            case 4:
                return "Complete!";
            case 3:
            case 2:
            case 1:
                return "Incomplete!";
            case 0:
                return "Dropped!";
            default:
                return "Invalid";
        }
    }

    public static double convertToCollegeRating(double average) {

        if (average > 100) {
            return -1; // Out of Range indicator
        } else if (average >= 98 && average <= 100) {
            return 1.00;
        } else if (average >= 95 && average <= 97) {
            return 1.25;
        } else if (average >= 92 && average <= 94) {
            return 1.50;
        } else if (average >= 89 && average <= 91) {
            return 1.75;
        } else if (average >= 86 && average <= 88) {
            return 2.00;
        } else if (average >= 83 && average <= 85) {
            return 2.25;
        } else if (average >= 80 && average <= 82) {
            return 2.50;
        } else if (average >= 77 && average <= 79) {
            return 2.75;
        } else if (average >= 75 && average <= 76) {
            return 3.00;
        } else if (average < 75 && average > 0) {
            return 5.00;
        } else if (average == 0) {
            return 0.00;
        } else {
            return -1;
        }
    }

    public static String getFinalRemarks(double average) {
        if (average > 75 && average <= 100) {
            return "Passed";
        } else if (average < 75 && average > 0) {
            return "Failed";
        } else if (average == 0) {
            return "Dropped";
        } else if (average > 100) {
            return "Out of Range";
        } else {
            return "Invalid Grade";
        }
    }
}