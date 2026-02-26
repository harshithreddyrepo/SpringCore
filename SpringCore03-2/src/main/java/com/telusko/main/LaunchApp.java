package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.telusko.bean.Employee;

public class LaunchApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       ApplicationContext container = new ClassPathXmlApplicationContext("applicationContext.xml");
       Employee emp1 = (Employee) container.getBean("emp1");
       Employee emp2 = (Employee) container.getBean("emp2");
       
       System.out.println(emp1);
       System.out.println(emp2);
      // Employee emp3 = container.getBean(Employee.class); Error: expected single matching bean but found 3: emp1,emp2,emp3
      // System.out.println(emp3);
       
	}

}
