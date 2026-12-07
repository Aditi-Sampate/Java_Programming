import java.util.*;

class program443
{
    public static void main(String A[])
    {
        //Synchronized 
        Hashtable <Integer,String> hobj = new Hashtable<Integer,String>();

        hobj.put(11,"Amit");
        hobj.put(12,"sagar");   
        hobj.put(13,"rohit");
        hobj.put(14,"pooja");
        
        System.out.println(hobj);

    }
}