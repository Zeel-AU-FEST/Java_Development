package videos;
interface TestInterface
{
    default void show()
    {
        System.out.println("Default Method Executed");
    }
}

class TestClass implements TestInterface
{

}
public class video3
{
    public static void main(String args[])
    {
        TestClass d = new TestClass();
        d.show();
    }
}