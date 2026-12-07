import java.util.*;

class program441
{
    public static void main(String A[])
    {
        //Non-Synchronized 
        HashMap <Integer,String> hobj = new HashMap<Integer,String>();

        hobj.put(11,"Amit");
        hobj.put(12,"sagar");
        hobj.put(13,"rohit");
        hobj.put(14,"pooja");
        hobj.put(13,"rohit");   //duplicate key

        System.out.println(hobj);

    }
}