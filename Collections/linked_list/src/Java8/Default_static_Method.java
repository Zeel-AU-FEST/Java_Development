package Java8;
interface StaticMethod
{
    static void name()
    {
        System.out.println("I am zeel");
    }
}
interface DefaultMethod
{
    default void name()
    {
        System.out.println("My name is zeel");
    }
}
class DefaultmethodExtender implements DefaultMethod
{

}
public class Default_static_Method {
    public static void main(String[] args) {
        StaticMethod.name();
        DefaultmethodExtender d1=new DefaultmethodExtender();
        d1.name();
    }
}
