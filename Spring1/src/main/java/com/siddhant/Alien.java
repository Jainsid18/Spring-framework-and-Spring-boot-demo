package com.siddhant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.beans.ConstructorProperties;

@Component
public class Alien
{
    @Value("24")
    private int age;
//    private Laptop laptop;

//    @Autowired  Its is a Field injection
//    @Qualifier("desktop")
    private Computer com;

    @Value("20000")
    private int salary;

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
        System.out.println("Hey Setter's Alien");
    }

//    public Laptop getLaptop() {
//        return laptop;
//    }
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }


    public Computer getCom() {
        return com;
    }
    @Autowired
    @Qualifier("laptop")
    public void setCom(Computer com) {
        this.com = com;
    }

    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Alien() {
        System.out.println("Alien Object created");
    }

//    public Alien(int age, Laptop laptop, int salary) {
//        this.age = age;
//        this.laptop = laptop;
//        this.salary = salary;
//    }

    public void code()
    {
        System.out.println("Code is compiling....");
        com.compile();
//        laptop.compile();
    }
}
