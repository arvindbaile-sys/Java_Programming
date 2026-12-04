import java.util.*;

class program409
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer>(10);

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);

        System.out.println(aobj);
        System.out.println(aobj.size());  //5
        System.out.println(aobj.contains(51)); //true
        System.out.println(aobj.contains(151)); //false
        System.out.println(aobj.get(2));  //51

        //aobj.remove(51); //51 is index value

        aobj.remove(2); // delete 51 value for [11, 21, 51, 101, 111] in array [11, 21, 101, 111]

        System.out.println(aobj);
    }
}