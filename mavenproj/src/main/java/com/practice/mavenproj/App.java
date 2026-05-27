package com.practice.mavenproj;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
/**
 * Driver file with main method
 *
 */


public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World" );
        ApplicationContext cont = new ClassPathXmlApplicationContext("config.xml");
        Customer cu = (Customer) cont.getBean("cust2");
        System.out.println(cu);
        
    }
}
