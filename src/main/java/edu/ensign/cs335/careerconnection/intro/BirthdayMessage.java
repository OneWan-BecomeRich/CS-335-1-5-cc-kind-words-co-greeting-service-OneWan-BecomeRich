package edu.ensign.cs335.careerconnection.intro;

public class BirthdayMessage {
    private String name;
    private int age;

    public BirthdayMessage(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}