package io.github.whitestudios;

import io.github.whitestudios.entities.Department;
import io.github.whitestudios.entities.HourContract;
import io.github.whitestudios.entities.Worker;
import io.github.whitestudios.enums.WorkerLevel;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String department, name, level, date, monthAndYear;
        double baseSalary, h_value, income;
        int n_contracts, hours;
        WorkerLevel workerlevel;
        Worker worker;
        List<HourContract> contracts = new ArrayList<>();

        System.out.print("Enter department's name: ");
        department = sc.nextLine();

        System.out.print("Enter worker data:\nName: ");
        name = sc.nextLine();

        System.out.print("Level: ");
        level = sc.nextLine();

        System.out.print("Base salary: ");
        baseSalary = sc.nextDouble();
        sc.nextLine();

        switch(level){
            case "JUNIOR":
                workerlevel = WorkerLevel.JUNIOR;
                break;
            case "MID_LEVEL":
                workerlevel = WorkerLevel.MID_LEVEL;
                break;
            case "SENIOR":
                workerlevel = WorkerLevel.SENIOR;
                break;
            default:
                System.out.printf("The worker level %s doesn't exists!\n", level);
                return;
        }

        worker = new Worker(name, workerlevel, baseSalary, contracts, new Department(department));

        System.out.print("How many contracts to this worker? ");
        n_contracts = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n_contracts; i++){
            System.out.printf("Enter contract #%d data:\nDate (DD/MM/YYYY): ", i + 1);
            date = sc.nextLine();

            System.out.print("Value per hour: ");
            h_value = sc.nextDouble();
            sc.nextLine();

            System.out.print("Duration (hours): ");
            hours = sc.nextInt();
            sc.nextLine();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            contracts.add(new HourContract(LocalDate.parse(date, formatter), h_value, hours));
        }

        System.out.print("Enter month and year to calculate income (MM/YYYY): ");
        monthAndYear =  sc.nextLine();
        DateTimeFormatter formatterMonthYear = DateTimeFormatter.ofPattern("MM/yyyy");
        YearMonth yearMonth = YearMonth.parse(monthAndYear, formatterMonthYear);
        income = worker.income(yearMonth.getYear(), yearMonth.getMonthValue());

        System.out.printf("Name: %s\n", worker.getName());
        System.out.printf("Department: %s\n", worker.getDepartment().getName());
        System.out.printf("Income for %s: %.2f\n", monthAndYear, income);

        sc.close();
    }
}
