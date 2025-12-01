package com.corejava.Inheritance;

public class Grandparent {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public Grandparent() {
        this.age = age;
        this.name = name;
        System.out.println("GrandParent constructor called");
    }
}
