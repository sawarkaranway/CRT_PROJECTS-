package com.practice.demo3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Helo" );
        ApplicationContext context = new ClassPathXmlApplicationContext("Autoconfig.xml");
        Emp e1 = context.getBean("emp1",Emp.class);
        System.out.println(e1);
    }
}
