package com.fsad.SpringDI_Skill4;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        @SuppressWarnings("resource")
		ApplicationContext context =
                new AnnotationConfigApplicationContext(StudentConfig.class);

        Student s = context.getBean(Student.class);

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        // setting values using setters
        s.setCourse(course);
        s.setYear(year);


        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
        System.out.println("Year       : " + year);

        sc.close();
    }
}