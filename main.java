package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import Entities.Company;
import Entities.Individual;
import Entities.TaxPayer;

public class main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<TaxPayer> list = new ArrayList<>();
		
		System.out.print("Enter the number of tax payers: ");
		Integer numberOfTaxPayers = sc.nextInt();
		for (int i = 1; i <= numberOfTaxPayers; i++) {
			System.out.println("Tax payer #" + i + " data:");
			System.out.print("Individual or company (i/c)? ");
			char option = sc.next().charAt(0);
			sc.nextLine();
			if (option == 'i') {
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Anual income: R$ ");
				Double anualIncome = sc.nextDouble();
				System.out.print("Health Expenditures: R$ ");
				Double healthExpenditures = sc.nextDouble();
				list.add(new Individual(name, anualIncome, healthExpenditures));
			}
			else if (option == 'c') {
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Anual income: R$ ");
				Double anualIncome = sc.nextDouble();
				System.out.print("Number of employees: ");
				Integer numberOfEmployees = sc.nextInt();
				list.add(new Company(name, anualIncome, numberOfEmployees));
			}
		}
		Double totalTaxes = 0.0;
		System.out.println();
		System.out.println("TAXES PAID:");
		for (TaxPayer obj : list) {
			System.out.println(obj.getName() + ": R$ " + String.format("%.2f", obj.tax()));
			totalTaxes = totalTaxes + obj.tax();
		}
		System.out.println();
		System.out.println("TOTAL TAXES: R$ " + String.format("%.2f", totalTaxes));
		
		sc.close();

	}

}
