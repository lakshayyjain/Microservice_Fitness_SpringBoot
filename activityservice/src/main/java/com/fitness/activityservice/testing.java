package com.fitness.activityservice;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Student{
    private String name = "Lakshay";

    public void show(){
        System.out.println("Hello, "+ name);
    }
}

public class testing {
    public void main(String[] args) throws Exception {
        // load Student class at Runtime
        Class<?> cls = Class.forName("com.fitness.activityservice.Student");

        // Create Object dynamically
        Object obj = cls.getDeclaredConstructor().newInstance();

        // Access Private field
        Field field = cls.getDeclaredField("name");
        field.setAccessible(true);
        field.set(obj, "Jain");

        //Invoke method dynamically
        Method method = cls.getMethod("show");
        method.invoke(obj);

    }
}