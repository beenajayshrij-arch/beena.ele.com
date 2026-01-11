package com.eley.studentinfomanagement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class MainMenu {
	static ArrayList<StudentInfo> list = new ArrayList<>();
	static Scanner sc = new Scanner(System.in);
	static String[] clubs = { "Google Dev", "Drone", "Arduino", "Hackers" };

	public static void main(String[] args) {

		while (true) {
			System.out.println("\n------ STUDENT INFO SYSTEM ------");
			System.out.println("1. Add Student");
			System.out.println("2. View All Students");
			System.out.println("3. Search Student");
			System.out.println("4. Compare 2 Students");
			System.out.println("5. Average CGPA");
			System.out.println("6. Sort by CGPA");
			System.out.println("7. Sort by Attendance");
			System.out.println("8. Top Performer");
			System.out.println("9. Exit");
			System.out.print("Enter choice: ");

			int ch = sc.nextInt();
			sc.nextLine();

			switch (ch) {
			case 1 -> addStudent();
			case 2 -> viewAll();
			case 3 -> search();
			case 4 -> compare();
			case 5 -> averageCGPA();
			case 6 -> sortByCgpa();
			case 7 -> sortByAttendance();
			case 8 -> top();
			case 9 -> System.exit(0);
			default -> System.out.println("Invalid!");
			}
		}
	}

	// ------------------- OPTIONS -----------------------

	static void addStudent() {
		try {
			System.out.print("Enter ID (e.g., C01 or 102): ");
			String id = sc.nextLine();

			System.out.print("Enter Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Major: ");
			String major = sc.nextLine();

			System.out.print("Enter CGPA: ");
			double cgpa = sc.nextDouble();

			System.out.print("Enter Attendance (0–100): ");
			int at = sc.nextInt();
			if (at < 0 || at > 100)
				throw new InvalidAttendanceException("Attendance must be 0–100.");

			System.out.print("Enter Internal Marks (0–50): ");
			int im = sc.nextInt();
			if (im < 0 || im > 50)
				throw new StudentIdMarksException("Internal must be 0–50.");

			sc.nextLine();
			System.out.print("Fee Status (yes/no/fully/partial): ");
			String fee = sc.nextLine();

			System.out.println("Choose Club:");
			for (int i = 0; i < clubs.length; i++)
				System.out.println((i + 1) + ". " + clubs[i]);
			int ci = sc.nextInt();
			String club = clubs[ci - 1];

			list.add(new StudentInfo(id, name, major, cgpa, at, im, fee, club));
			System.out.println("Student Added!");

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
			sc.nextLine();
		}
	}

	static void viewAll() {
		if (list.isEmpty())
			System.out.println("No data.");
		else
			list.forEach(System.out::println);
	}

	static void search() {
		try {
			System.out.print("Enter ID to search: ");
			String id = sc.nextLine();
			StudentInfo s = find(id);
			System.out.println(s);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	static StudentInfo find(String id) throws StudentNotFoundException {
		return list.stream().filter(s -> s.getId().equalsIgnoreCase(id)).findFirst()
				.orElseThrow(() -> new StudentNotFoundException("Student not found."));
	}

	static void compare() {
		try {
			System.out.print("Enter ID 1: ");
			StudentInfo s1 = find(sc.nextLine());

			System.out.print("Enter ID 2: ");
			StudentInfo s2 = find(sc.nextLine());

			PerformanceEvaluation pe = new PerformanceEvaluator();
			System.out.println(pe.compareBoth(s1, s2));
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	static void averageCGPA() {
		double avg = list.stream().mapToDouble(StudentInfo::getCgpa).average().orElse(0);
		System.out.println("Average CGPA: " + avg);
	}

	static void sortByCgpa() {
		list.sort(Comparator.comparingDouble(StudentInfo::getCgpa).reversed());
		viewAll();
	}

	static void sortByAttendance() {
		list.sort(Comparator.comparingInt(StudentInfo::getAttendance).reversed());
		viewAll();
	}

	static void top() {
		list.stream().max(Comparator.comparingDouble(StudentInfo::getCgpa)).ifPresent(System.out::println);
	}
}
