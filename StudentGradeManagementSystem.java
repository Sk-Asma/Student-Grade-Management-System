import java.util.Scanner; //scanner class is used to take input from user

public class StudentGradeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); //creating a scanner obj
        //class, reference_var, new-obj, 

        // Get student details
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine(); //nextLine()---scanner method
        //data_type, var_name, scanner_obj, reads an int from keyboard

        System.out.print("Enter marks in Subject 1: ");
        int m1 = sc.nextInt(); //using int bcz marks are whole nums

        System.out.print("Enter marks in Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks in Subject 3: ");
        int m3 = sc.nextInt();

        // Calculate total and average
        int total = m1 + m2 + m3;
        double average = total / 3.0;

        // Display student details
        System.out.println("\n----- Student Result -----");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        // Calculate grade
        if (average >= 90) {
            System.out.println("Grade: A");
        } 
        else if (average >= 75) {
            System.out.println("Grade: B");
        } 
        else if (average >= 50) {
            System.out.println("Grade: C");
        } 
        else {
            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}