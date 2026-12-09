enum Status //check README
{
    Running,Failed,Pending,Success;
}
public class Enum
{
    public static void main(String[] args)
    {
        Status s=Status.Running;
        System.out.println(s);
        Status[] ss=Status.values();
        System.out.println(ss[0]);
        for(Status st:ss)
        {
            System.out.println(st+" "+st.ordinal());
        }
    }
}