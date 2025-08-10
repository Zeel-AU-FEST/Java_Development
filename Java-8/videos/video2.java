package videos;

@FunctionalInterface
interface car
{
    public void m1();
}
@FunctionalInterface
interface bike extends car
{
    public void m1();
}

public class video2 {
    public static void main(String[] args) {
        System.out.println("hello");
        A a=new A();
        a.show();
    }
}
interface Intera
{
    public void m1();
}

class A
{
    int x=100 ;
    public void show() {
        int x = 10;
        Intera i = () -> {
            System.out.println(this.x);
        };
            i.m1();
            this.x=999;
        System.out.println(this.x);
    }
}

