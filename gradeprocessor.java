
import java.util.Scanner;

class GradeProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mark 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter mark 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter mark 3: ");
        int m3 = sc.nextInt();

        double w1 = 0.4;
        double w2 = 0.3;
        double w3 = 0.3;

        double average = m1 * w1 + m2 * w2 + m3 * w3;

        String grade = average >= 90 ? "A" :
                       average >= 75 ? "B" :
                       average >= 60 ? "C" : "F";

        int count = (m1 >= 35 ? 1 : 0)
                  + (m2 >= 35 ? 1 : 0)
                  + (m3 >= 35 ? 1 : 0);

        boolean pass = average >= 40 && count >= 2;

        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));

        sc.close();
    }
}

