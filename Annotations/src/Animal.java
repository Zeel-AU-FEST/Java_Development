public class Animal {
  void greet() {
    System.out.println("hey i am animal ");
  }
}

class monkey extends Animal {
  @Override
  void greet() {
    System.out.println("hey i am monkey");
  }
}

