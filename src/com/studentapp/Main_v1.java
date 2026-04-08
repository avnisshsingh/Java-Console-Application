package com.studentapp;

public class Main_v1 {

	public static void main(String[] args) {
		System.out.println("******************** Student Management System ********************");
		System.out.println("**************************** Welcome ****************************");

		Student s1;
		s1 = new Student("Avnissh", 23, "S-23");
		s1.enrollCourse("Java");
		s1.enrollCourse("Java");
		s1.enrollCourse("Selenium");
		s1.enrollCourse("TestNG");
		s1.enrollCourse("Devops");
		//System.out.println(s1);		
		s1.printStudentInfo();

		Student s2 = new Student("Krishna", 32, "S-32");
		s2.enrollCourse("Devops");
		s2.printStudentInfo();
		
		Student s3 = new Student("Radha", 33, "S-33");
		s3.enrollCourse("Java");
		s3.printStudentInfo();
		
	}

}
