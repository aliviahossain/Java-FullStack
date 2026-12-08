interface A
{
    int age=19;
    String area="Kolkata";
    void show();
    void config();
}
class B implements A
{
    public void show()
    {
        System.out.println("In show");
    }
    public void config()
    {
        System.out.println("In config");
    }
}
class Interface
{
    public static void main(String[] args){
        A obj=new B();
        obj.show();
        obj.config();
        System.out.println(A.area);
    }
}