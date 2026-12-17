import java.util.Scanner;

class program345
{
    public static int Summation(int Arr[])
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }
        return iSum;
    }
    public static float Average(int Arr[])
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }
        return ((float)iSum / (float)Arr.length);
    }

    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0;
        int ptr[] = null;
        int iRet = 0;
        float fRet = 0.0f;

        Scanner scanner = null;

        scanner = new Scanner(System.in);

        System.out.println("Enter the number of element : ");

        iSize = scanner.nextInt();

        //step 1 : Alocate the memory
        ptr = new int[iSize];

        //step 2 : USE the memory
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

        iRet = Summation(ptr);

        System.out.println("Assition is : "+iRet);
        
        fRet = Average(ptr);

        System.out.println("Average is : "+fRet);

        //Step 3 : Dallocate the memory
        scanner = null;
        ptr = null;

        System.gc();
    } 
}