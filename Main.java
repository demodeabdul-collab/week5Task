import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        HoursCalculator myCalculator = new HoursCalculator();
      Scanner scanner = new Scanner(System.in);
      System.out.println("Enter the number of days");
      int day = scanner.nextInt();
        myCalculator.calculateHours(day);
        myCalculator.calculateHoursToString();
    }
}