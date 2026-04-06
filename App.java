package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

<<<<<<< HEAD
        Student student = (Student) context.getBean("student");
=======
        Student student = context.getBean(Student.class);
>>>>>>> 184e5bd (first commit)

        student.display();
    }
}