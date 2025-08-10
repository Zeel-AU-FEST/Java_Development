package com.zeel.RestApp.DTO;

public class Person {
    private String name;
    private String gender;
    private String city;
    private  int age;
    private String education;

    public Person(String name, String gender, String city, int age, String education) {
        this.name = name;
        this.gender = gender;
        this.city = city;
        this.age = age;
        this.education = education;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                ", education='" + education + '\'' +
                '}';
    }
}
