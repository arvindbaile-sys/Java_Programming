import java.util.*;

class program410
{
    public static void main(String A[])
    {
        ArrayList <String> aobj = new ArrayList <String>(10);

        aobj.add("PPA");
        aobj.add("LB");
        aobj.add("Python");
        aobj.add("Angular");
        aobj.add("LSP");

        System.out.println(aobj);
        System.out.println(aobj.size());  //5
        System.out.println(aobj.contains("LSP")); //true
        System.out.println(aobj.contains("Javascript")); //false
        System.out.println(aobj.get(2));  //51

        //aobj.remove(51); //51 is index value

        aobj.remove(2); // delete 51 value for [11, 21, 51, 101, 111] in array [11, 21, 101, 111]

        System.out.println(aobj);
    }
}