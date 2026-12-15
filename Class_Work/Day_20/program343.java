import java.util.Scanner;

class program343
{
    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0;
        int ptr[] = null;            // int *ptr = NULL;

         Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of element : ");

        iSize = scanner.nextInt();

        // ptr = (int *)malloc(sizeof(int) * iSize); in c
        // ptr = new int[iSize] in Cpp

        //Alocate the memory
        ptr = new int[iSize];

        // USE the memory
        System.out.println("Enter the elements : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        System.out.println("Elements of thr array are : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            System.out.println(ptr[iCnt]);
        }

        //Step 3 : Dallocate the memory
    } 
}