package com.siddhant.SpringBootDemo.service;

import com.siddhant.SpringBootDemo.model.Laptop;
import com.siddhant.SpringBootDemo.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    private LaptopRepository repo;
    public void addLaptop(Laptop lap)
    {
         repo.save(lap);
    }
    public boolean isGoodForProg(Laptop lap)
    {
        return true;
    }
}
