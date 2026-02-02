package com.inheritance;
/*Write a Java program that creates a class hierarchy for employees of a company. 
 * The base class should be Employee, with subclasses Manager, Developer, and Programmer. 
 * Each subclass should have properties such as name, address, salary, and job title. 
 * Implement methods for calculating bonuses, generating performance reports, and managing projects.
 */

class Employee{
	private String name;
	private String Address;
	private  String JobTitle;
	double salary;
	//constractor
	public Employee(String name, String address, String jobTitle, double salary) {
		super();
		this.name = name;
		Address = address;
		JobTitle = jobTitle;
		this.salary = salary;
	}
	void printBonus(double bonouspercentage){
		double bonous= salary * bonouspercentage;
		salary += bonous;
		System.out.println("bonous salary: " + salary);
		}
	void calculateBonus() {
		printBonus(0.20);
	}
	void performancecalculated() {
		System.out.println("Excellent leadership and project handling");
	}
	void managingprojects(int projects) {
		System.out.println("projects managed: " + projects);
	}
	
	void displaydetails() {
		System.out.println("Name of the employee: " +name);
		System.out.println("Adress of person: "+Address);
		System.out.println("Job title:" +JobTitle);
		System.out.println("salary: " + salary);
	}
}
class Manager extends Employee{
	
	public Manager(String name, String address, String jobTitle, double salary) {
		super(name, address, jobTitle, salary);
	}
	@Override
	void calculateBonus(){
		printBonus(0.20);
		}
	@Override
	void performancecalculated() {
		System.out.println("Good managirial skils and project handling");
	}
	
	@Override
	void displaydetails() {
		super.displaydetails();
		}
	}
class Developer extends Employee{

	public Developer(String name, String address, String jobTitle, double salary) {
		super(name, address, jobTitle, salary);
	}
	@Override
	void calculateBonus(){
		printBonus(0.30);
		}
	
	@Override
	void performancecalculated() {
		System.out.println("Excellent Developing Skills good work!!");
	}
	@Override
	void displaydetails() {
		super.displaydetails();
		}
	}

public class EmployeeHirarcy {
	public static void main(String args[]) {
		System.out.println("------officer details-----");
		Employee e1= new Employee("lavanya","ongole","officer",20000);
		e1.displaydetails();
		e1.calculateBonus();
		e1.performancecalculated();
		e1.managingprojects(3);
		Manager m2 = new Manager("sowji","btc","manager",10000);
		System.out.println();
		System.out.println("------Manager details-----");
		m2 .displaydetails();
		m2 .calculateBonus();
		m2 .performancecalculated();
		m2 .managingprojects(8);
		Developer d1 = new Developer("pavani","kurnool","developer",5000);
		System.out.println("------Developer details-----");
		d1.displaydetails();
		d1.calculateBonus();
		d1.performancecalculated();
		d1.managingprojects(5);
	}

}
