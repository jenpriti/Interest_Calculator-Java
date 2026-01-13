import java.util.Scanner;

public class InterestCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double principal, rate, time;
        double simpleInterest, compoundInterest;

        // Input values
        System.out.print("Enter Principal Amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rate = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        time = sc.nextDouble();

        // Simple Interest formula
        simpleInterest = (principal * rate * time) / 100;

        // Compound Interest formula
        compoundInterest = principal * Math.pow((1 + rate / 100), time) - principal;

        // Output
        System.out.println("\nSimple Interest = " + simpleInterest);
        System.out.println("Compound Interest = " + compoundInterest);

        sc.close();
    }
}