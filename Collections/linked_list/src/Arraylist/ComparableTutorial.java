package Arraylist;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

class student implements Comparable<student> {
  private int age;
  private String name;

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  @Override
  public String toString() {
    return "student{" + "age=" + age + ", name='" + name + '\'' + '}';
  }

  public student(int age, String name) {
    this.age = age;
    this.name = name;
  }

  @Override
  public int compareTo(student that) {
    if (this.age > that.age) {
      return 1;
    } else return -1;
  }
}

public class ComparableTutorial {
  public static void main(String[] args) {
    List<student> students = new ArrayList<>();
    student s1 = new student(15, "kimi");
    student s2 = new student(12, "dwij");
    student s3 = new student(20, "zeel");
    students.add(s1);
    students.add(s2);
    students.add(s3);
    System.out.println(students);
    Collections.sort(students);
    System.out.println(students);
  }
}
