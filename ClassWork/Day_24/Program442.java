import java.util.*;

class program442
{
    public static void main(String A[])
    {
        //Non-Synchronized 
        HashMap <Integer,String> hobj = new HashMap<Integer,String>();

        hobj.put(11,"Amit");
        hobj.put(12,"Amit");    //duplicate value
        hobj.put(13,"rohit");
        hobj.put(14,"pooja");
        hobj.put(13,"rohitX");   //duplicate key

        System.out.println(hobj);

    }
}