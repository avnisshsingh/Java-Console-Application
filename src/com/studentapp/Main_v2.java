package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main_v2 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("******************** Student Management System ********************");
		System.out.println("**************************** Welcome ****************************");

		studentList = new ArrayList<Student>();
		Student s1;
		s1 = new Student("Avnissh", 23, "S-23");
		s1.enrollCourse("Java");
		s1.enrollCourse("Java");
		s1.enrollCourse("Selenium");
		s1.enrollCourse("TestNG");
		s1.enrollCourse("Devops");
		// System.out.println(s1);
		// s1.printStudentInfo();

		Student s2 = new Student("John", 32, "S-32");
		s2.enrollCourse("Devops");
		// s2.printStudentInfo();

		Student s3 = new Student("Ranbir", 33, "S-33");
		s3.enrollCourse("Java");
		// s3.printStudentInfo();

		Student s4 = new Student("Ajay", 35, "S-41");
		s4.enrollCourse("Java");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		Student result = findStudentById("S-33a");
		System.out.println("Result = " + result);

		sortByName();
	}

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
