class A
{
    public void show()
    {
        System.out.println("In A show");
    }
}
class AbstractInnerclass
{
    public static void main(String[] args)
    {
        A obj=new A()
        {
            public void show()
            {
                System.out.println("New show");
            }
        };
        obj.show();
    }
}