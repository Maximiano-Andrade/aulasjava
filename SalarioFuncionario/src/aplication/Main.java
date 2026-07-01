package aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import entities.Department;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;

public class Main {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		
		System.out.print("Enter departmenr's name: ");
		String nameDepartment = sc.nextLine();
		
		System.out.println("Enter works date:");
		System.err.print("Name: ");
		String name =  sc.nextLine();
		
		System.out.print("Level: ");
		String level = sc.nextLine();
		
		System.out.print("Base salary: ");
		Double salary = sc.nextDouble();
		
		Worker worker = new Worker(name, WorkerLevel.valueOf(level), salary, new Department(nameDepartment));
		
		
		System.out.println();
		System.out.print("How many contracts to this worker? ");
		Integer contracts = sc.nextInt();;
		
		for(int i = 0; i < contracts; i++) {
			sc.nextLine();
			System.out.println("Enter contract #"+(i+1)+" data:");
			System.out.print("Date (DD/MM/YYYY): ");
			Date contractDate = sdf.parse(sc.next());
			
			System.out.print("Value per hour: ");
			Double valueHour = sc.nextDouble();
			
			System.out.print("Duration (hours): ");
			Integer hours = sc.nextInt();
			
			worker.addContract(new HourContract(contractDate, valueHour, hours));							
		}
		System.out.println();
		System.out.print("Enter month and year to calculate income (MM/YYY): ");
		String monthAndYear = sc.next();
		int month = Integer.parseInt(monthAndYear.substring(0, 2));
		int year = Integer.parseInt(monthAndYear.substring(3));
		System.out.println("Name: " + worker.getName());
		System.out.println("Department: "+ worker.getDepartment().getName());
		System.out.println("Income: "+ worker.income(year, month));
		
		
		sc.close();

	}

}
