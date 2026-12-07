import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;


import entities.Worker;
import entities.enums.WorkerLevel;
import entities.Department;
import entities.HourContract;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
		
		System.out.println("FUNCIONÁRIO | CONTRATO: adicionar ");
		System.out.println(" ");
		System.out.print("Enter department's name: ");
		String departmentName = sc.nextLine();
		System.out.println("Enter worker data: ");
		System.out.print("Name: ");
		String workerName = sc.nextLine();
		System.out.print("Level: ");
		String workerLevel = sc.nextLine();
		System.out.print("Base salary: ");
		double baseSalary = sc.nextDouble();
		
		Worker worker = new Worker(
			    workerName,
			    WorkerLevel.valueOf(workerLevel),
			    baseSalary,
			    new Department(departmentName)
			);
		
		System.out.print("How many constract to this worker? ");
		int n = sc.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("Enter contract #"+ i);
			System.out.print("Date (dd-mm-yyyy): ");
			Date contractDate = sdf.parse(sc.next());
			System.out.print("Value Per Hours: ");
			double valuePerHour = sc.nextDouble();
			System.out.print("Duration (hours): ");
			int hours = sc.nextInt();
			HourContract contract = new HourContract(contractDate, valuePerHour, hours);
			worker.addContract(contract);
			
		}
		System.out.println("");
		System.out.print("Enter month and year to calculate income (mm/yyyy): ");
		String monthAndYear = sc.next();
		int month = Integer.parseInt(monthAndYear.substring(0, 2));
		int year = Integer.parseInt(monthAndYear.substring(3));
		
		System.out.println("NAME: "+ worker.getName());
		System.out.println("DEPARTMENT: "+ worker.getDepartment());
		System.out.println("Income for: "+monthAndYear);




	}

}
