abstract class Car
{
    public abstract void drive();
    public abstract void fly();
    public void playMusic()
    {
        System.out.println("Music playing...");
    }

}
abstract class WagonR extends Car
{
    public void drive()
    {
        System.out.println("Driving...");
    }
}
class UpdateWagonR extends WagonR
{
    public void fly()
    {
        System.out.println("Flying...");
    }
}
public class Abstract
{
    public static void main(String[] args)
    {
        Car obj = new UpdateWagonR();
        obj.drive();
        obj.playMusic();
    }
}