package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main_v4 {

	public static List<Student> studentList;
	public static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("******************** Student Management System ********************");
		scanner = new Scanner(System.in);
		studentList = new ArrayList<Student>();
		while (true) {
	
			System.out.println("**************************** Welcome ****************************");
			System.out.println("Select an option : ");
			System.out.println("1. Register a Student ");
			System.out.println("2. Find a Student with Id ");
			System.out.println("3. List all Student information ");
			System.out.println("4. List Student information in sorted order ");
			System.out.println("5. Exit ");

			int option = scanner.nextInt();

			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;

			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid Option Selected");

			}
		}

	}

	public static void sortByName() {

		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());
		Collections.sort(studentList, studentNameComparator);
		//System.out.println(studentList);
		printAllStudentData();
	}

	public static Student findStudentById(String studentId) {
		Student result = null;
		try {
			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Student Found !!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with Id = " + studentId + " not found");
		}
		return result;
	}

	public static void enrollStudent(Scanner scanner2) {

		System.out.println("Enter the Student Name : ");
		String studentName = scanner2.next();

		System.out.println("Enter the Student Age : ");
		int studentAge = scanner2.nextInt();

		System.out.println("Enter the Student Id : ");
		String studentId = scanner2.next();

		Student s = new Student(studentName, studentAge, studentId);
		studentList.add(s);

		while (true) {
			System.out.println("Enter the Course to be Enrolled : type DONE to EXIT");
			String courseName = scanner2.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			s.enrollCourse(courseName);
			System.out.println("Enrolled to the Course !!! ");
		}
		s.printStudentInfo();
	}

	public static void findStudentById(Scanner scanner2) {
		Student studentFound = null;
		System.out.println("Enter the Student ID :  ");
		String studentId = scanner2.next();
		try {
			studentFound = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Student Found !!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with Id = " + studentId + " not found");
		}
		studentFound.printStudentInfo();
	}

	public static void printAllStudentData() {
		if (studentList.size() > 0) {
			System.out.println("===========================");
			for (Student student : studentList) {
				student.printStudentInfo();
			}
			System.out.println("===========================");
		} else {
			System.err.println("No Record FOUND !!! ");
		}
	}

	private static void exit() {
		System.out.println("========= GOOD BYE =========");
		System.exit(0);
	}

}
