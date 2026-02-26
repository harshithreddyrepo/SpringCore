package com.telusko.main;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

import com.telusko.bean.Employee;

public class LazyLoadingApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
	    /*  ClassPathResource resource = new ClassPathResource("applicationContext.xml"); 
	        XmlBeanFactory container = new XmlBeanFactory(resource);
		    container.getBean(Employee.class);
		 */
	    

        // Create BeanFactory container
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();

        // Load bean definitions from XML into the factory
        XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(factory);
        reader.loadBeanDefinitions("applicationContext.xml");
        reader.loadBeanDefinitions("applicationcontext2.xml");
        
        
        Employee emp1=(Employee)factory.getBean("emp2");
        Employee emp2=(Employee)factory.getBean("emp4");
	    
        System.out.println(emp1);
        System.out.println(emp2);
	    

	}

}
