import java.util.*;

class program450
{
    public static void main(String A[])
    {
        TreeMap <Integer,String> hobj = new TreeMap<Integer,String>();
        
        hobj.put(13,"rohit");
        hobj.put(14,"pooja");
        hobj.put(11,"Amit");
        hobj.put(12,"sagar");
       
        System.out.println(hobj);
        
        for(Map.Entry <Integer,String> eobj : hobj.entrySet())
        {
            System.out.println("Key : "+eobj.getKey()+" Value :"+eobj.getValue());
            
        }
    }
}