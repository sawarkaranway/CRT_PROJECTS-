package com.practice.demospring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hey" );
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        User user = context.getBean("User1",User.class);
        System.out.println(user);
        
        User user2 = context.getBean("User2",User.class);
        System.out.println(user2);
    }
}
