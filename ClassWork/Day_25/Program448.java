import java.util.*;

class program448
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
        
        for(Map.Entry <Integer,String> eobj : hobj.entrySet())
        {
            System.out.println("Key : "+eobj.getKey()+" Value :"+eobj.getValue());
            
        }


    }
}