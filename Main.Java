
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        students.add(name);

        System.out.println("Student added successfully!");

        System.out.println("Student List: " + students);

        sc.close();
    }
}
