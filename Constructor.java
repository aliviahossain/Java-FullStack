class Constructor
{
    public Constructor() //Constructor doesn't return anything
    {
        System.out.println("Hey we in default constructor");
        age=18;
        name="John";

    }
        public Constructor(int a, String n) //Parameterized constructor
    {
        System.out.println("Hey we in parameterized constructor");
        age=a;
        name=n;

    }
}