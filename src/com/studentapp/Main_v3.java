package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main_v3 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("******************** Student Management System ********************");
		System.out.println("**************************** Welcome ****************************");
		studentList = new ArrayList<Student>();
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter student Name : ");
		String name  = scanner.next();
		System.out.println("Enter student Age :");
		int age  = scanner.nextInt();
		
	}

	@SuppressWarnings("unused")
	private static void sortByName() {
		
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());	
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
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
}
