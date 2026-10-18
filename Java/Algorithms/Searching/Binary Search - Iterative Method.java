import java.util.*;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), Key = sc.nextInt();
        int[] Array = new int[N];
        for (int i = 0; i < Array.length; i ++)
            {
                Array[i] = sc.nextInt();
            }
        int Result = binary_search(Array, Key);
        if (Result == -1)
            {
                System.out.println(Key + " is not found in the Array.");
            }
        else
            {
                System.out.println(Key + " is found at index " + Result + ".");
            }
        sc.close();
    }
    public static int binary_search(int[] Array, int Key)
    {
        int Low = 0, High = Array.length - 1;
        while (Low <= High)
            {
                int Mid = (Low + High) /2;
                if (Array[Mid] == Key)
                    {
                        return Mid;
                    }
                else if (Array[Mid] > Key)
                    {
                        High = Mid - 1;
                    }
                else
                    {
                        Low = Mid + 1;
                    }
            }
        return -1;
    }
}