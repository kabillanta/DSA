import java.util.Scanner;

public class DayFifteen {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inputs
        String workerType = sc.nextLine().trim();
        int experience = sc.nextInt();
        int performanceScore = sc.nextInt();
        int projects = sc.nextInt();

        int baseSalary = 0;
        int allowance = 0;
        int bonus = 0;

        // Salary rules
        if (workerType.equals("Permanent")) {
            if (experience >= 10) {
                baseSalary = 100000;
            } else if (experience >= 5) {
                baseSalary = 70000;
            } else {
                baseSalary = 50000;
            }

            // Allowance rule
            if (projects > 5) {
                allowance = 5000;
            }

        } else if (workerType.equals("Contract")) {
            if (experience >= 5) {
                baseSalary = 60000;
            } else {
                baseSalary = 40000;
            }

            // Allowance rule
            if (projects > 3) {
                allowance = 3000;
            }

        } else if (workerType.equals("Intern")) {
            baseSalary = 20000;
            allowance = 0;
        } else {
            System.out.println("Invalid Worker Type!");
            sc.close();
            return;
        }

        // Bonus rules
        if (performanceScore >= 90) {
            bonus = (int)(0.20 * baseSalary);
        } else if (performanceScore >= 75) {
            bonus = (int)(0.10 * baseSalary);
        } else {
            bonus = 0;
        }

        int totalSalary = baseSalary + bonus + allowance;

        // Output
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Allowance: " + allowance);
        System.out.println("Total Salary: " + totalSalary);

        sc.close();
    }
}
