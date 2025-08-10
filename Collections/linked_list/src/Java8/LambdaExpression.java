package Java8;
 @FunctionalInterface
 interface Addable
 {
     void add(int a, int b);
 }
 class LambdaTutorial {
    public static void main(String[] args) {
        Addable sum = (a, b) -> {
            int c = a + b;
            System.out.println("Sum: " + c);
        };
        sum.add(10, 20);
    }
}
public class LambdaExpression {
    public static void main(String[] args) {
    LambdaTutorial l1=new LambdaTutorial();
    }
}




