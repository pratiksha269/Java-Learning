package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        XML BASED CONFIG
//        created spring container and spring object as well(depending upon how many time you call bean) and configuration of container is mentioned in xml
//        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
////        getBean give you the object
//        Alien obj = (Alien) context.getBean("alien");
//        obj.code();

//        JAVA BASE CONFIG

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Desktop desk = context.getBean(Desktop.class);
        desk.compile();
    }
}
