package com.example.app;

public class App {

    public static void main(String[] args) {

        if (args.length != 4) {
            System.out.println("Usage: java -jar demo-app.jar <studentName> <mark1> <mark2> <mark3>");
            System.out.println("Example: java -jar demo-app.jar Bhumi 85 90 88");
            return;
        }

        String studentName = args[0];

        int mark1;
        int mark2;
        int mark3;

        try {
            mark1 = Integer.parseInt(args[1]);
            mark2 = Integer.parseInt(args[2]);
            mark3 = Integer.parseInt(args[3]);
        } catch (NumberFormatException e) {
            System.out.println("Error: Marks must be valid numbers.");
            return;
        }

        if (!isValidMark(mark1) || !isValidMark(mark2) || !isValidMark(mark3)) {
            System.out.println("Error: Marks must be between 0 and 100.");
            return;
        }

        int total = calculateTotal(mark1, mark2, mark3);
        double percentage = calculatePercentage(total, 300);
        String grade = calculateGrade(percentage);

        System.out.println("========== STUDENT GRADE CALCULATOR ==========");
        System.out.println("Student Name : " + studentName);
        System.out.println("Subject 1    : " + mark1);
        System.out.println("Subject 2    : " + mark2);
        System.out.println("Subject 3    : " + mark3);
        System.out.println("Total Marks  : " + total);
        System.out.println("Percentage   : " + String.format("%.2f", percentage));
        System.out.println("Grade        : " + grade);
    }

    public static boolean isValidMark(int mark) {
        return mark >= 0 && mark <= 100;
    }

    public static int calculateTotal(int mark1, int mark2, int mark3) {
        return mark1 + mark2 + mark3;
    }

    public static double calculatePercentage(int total, int maxMarks) {
        return (total * 100.0) / maxMarks;
    }

    public static String calculateGrade(double percentage) {

        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "Fail";
        }
    }
}
