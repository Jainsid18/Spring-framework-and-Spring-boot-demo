package com.siddhant.Config;

import com.siddhant.Alien;
import com.siddhant.Computer;
import com.siddhant.Desktop;
import com.siddhant.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.siddhant")
public class AppConfig {





//    @Bean(name={"com2","beans","data"}) you can use multiple name
//    @Bean(name="com2")
//    @Scope("prototype")
//    public Desktop desktop()
//    {
//        return new Desktop();
//    }
//
//    @Bean
//    public Alien alien(@Autowired Computer com)
//    {
//        Alien obj=new Alien();
//        obj.setAge(25);
//        obj.setCom(com);
//        return obj;
//    }
//
//    @Bean
//    @Primary
//    public Laptop laptop()
//    {
//        return new Laptop();
//    }

}
