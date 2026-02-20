import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String moduleCode;
        String courseName = "";
        int tuitionFee = 0;

        System.out.println("===== Welcome to VUPay =====");
        System.out.print("Enter Module Code (BSF, BIT, BCS, BCE): ");
        moduleCode = input.nextLine().toUpperCase();

        switch(moduleCode)
        {
            case "BSF":
                courseName = "BSc Software Engineering";
                tuitionFee = 900000;
                break;

            case "BIT":
                courseName = "BSc Information Technology";
                tuitionFee = 750000;
                break;

            case "BCS":
                courseName = "BSc Computer Science";
                tuitionFee = 800000;
                break;

            case "BCE":
                courseName = "BSc Computer Engineering";
                tuitionFee = 950000;
                break;

            default:
                System.out.println("Wrong Module Code details");
                return;
        }

        System.out.println("\n===== Course Details =====");
        System.out.println("Module Code : " + moduleCode);
        System.out.println("Course Name : " + courseName);
        System.out.println("Tuition Fee : " + tuitionFee + " UGX");

        input.close();
    }
}