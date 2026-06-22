package com.example.devtooltest;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.support.DefaultBeanNameGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tk.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan(value = {"com.example.devtooltest.dao.mapper"}, nameGenerator = DefaultBeanNameGenerator.class)
public class DevToolTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(DevToolTestApplication.class, args);
    }

}
