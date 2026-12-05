import java.util.*;

class program411
{
    public static void main(String A[])
    {
        ArrayList <Float> aobj = new ArrayList <Float>();

        aobj.add(10.5f);
        aobj.add(20.5f);
        aobj.add(30.5f);
        aobj.add(40.5f);
        aobj.add(50.5f);

        System.out.println(aobj);
        System.out.println(aobj.size());  //5
        System.out.println(aobj.contains(30.5f)); //true
        System.out.println(aobj.contains(70.5f)); //false
        System.out.println(aobj.get(2));  //30.5

        //aobj.remove(51); //51 is index value

        aobj.remove(2); // delete 51 value for [11, 21, 51, 101, 111] in array [11, 21, 101, 111]

        System.out.println(aobj);
    }
}