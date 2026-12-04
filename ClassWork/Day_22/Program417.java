class program417
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Amit";
        sobj.marks = 89.78f;
        sobj.city = "Pune";

        System.out.println(sobj);


    }
}
class Student
{
    public int Rno;
    public String Name;
    public float marks;
    public String city;

    public String toString()
    {
        return "Inside toString method";
    }
}

