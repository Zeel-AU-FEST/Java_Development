package Java8;
@FunctionalInterface
interface Animal
{
     void Animal();
}
@FunctionalInterface
interface Dog extends Animal {
    void Animal();
}
class cat implements Animal
{
    @Override
    public void Animal()
    {
        System.out.println("Animal");
    }
}
public class functionalInterface {
    public static void main(String[] args) {
        System.out.println();

        Animal animal=new cat();
        animal.Animal();
    }
}
