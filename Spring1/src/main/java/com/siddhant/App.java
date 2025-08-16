package com.siddhant;

import com.siddhant.Config.AppConfig;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.ResolvableType;
import org.springframework.core.env.Environment;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
        Alien obj1=  context.getBean(Alien.class);
        obj1.code();
        System.out.println(obj1.getSalary());
        System.out.println(obj1.getAge());


//        Desktop dt=context.getBean("com2" , Desktop.class);
//        dt.compile();
//
//        Desktop dt1=context.getBean("com2" , Desktop.class);
//        dt1.compile();






//        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//        Alien obj1= (Alien) context.getBean("alien");
//        obj1.code();
//        System.out.println(obj1.getSalary());
//        System.out.println(obj1.getAge());

//        Alien obj2= (Alien) context.getBean("alien");
//        obj2.code();


    }
}
