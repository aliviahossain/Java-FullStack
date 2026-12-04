class StrBuffer
{
    public static void main(String[] args)
    {
        StringBuffer sb = new StringBuffer("Alivia");
        System.out.println(sb.capacity()); // Output: 22 , 6+16=22
        System.out.println(sb.length());
        sb.append(" Hossain");
        System.out.println(sb);
        String str=sb.toString();
        System.out.println(str);
        sb.insert(0,"Java ");
        System.out.println(sb);
    }
}