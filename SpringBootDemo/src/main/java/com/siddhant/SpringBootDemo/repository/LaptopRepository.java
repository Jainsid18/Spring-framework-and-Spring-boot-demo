package com.siddhant.SpringBootDemo.repository;

import com.siddhant.SpringBootDemo.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {

    public void save(Laptop lap)
    {
        System.out.println("Database is connected....");
    }
}
