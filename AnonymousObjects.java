
class A
{
    public A()
    {
        System.out.println("Object created");
    }

    public void show()
    {
        System.out.println("In show");
    }
}

public class AnonymousObjects
{
    public static void main(String[] args)
    {
        int marks = 99;

        new A();          // Anonymous object
        new A().show();   // Anonymous object calling method

        A obj = new A();  // Named object
        obj.show();
    }
}
