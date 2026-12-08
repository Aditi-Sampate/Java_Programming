import java.util.*;

class program447
{
    public static void main(String A[])
    {
        //Non-Synchronized 
        HashMap <Integer,String> hobj = new HashMap<Integer,String>();

        hobj.put(11,"Amit");
        hobj.put(12,"sagar");
        hobj.put(13,"rohit");
        hobj.put(14,"pooja");

        System.out.println(hobj);
        
        Set keys = hobj.keySet();

        System.out.println(keys);

        System.out.println(hobj.containsKey(12));
        System.out.println(hobj.containsKey("rohit"));
        



    }
}