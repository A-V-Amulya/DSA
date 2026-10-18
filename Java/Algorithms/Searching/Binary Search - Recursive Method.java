import java.util.*;
class Main
{
    public static void main(String[] arg)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), Key = sc.nextInt();
        int[] Array = new int[N];
        for (int i = 0; i < N; i ++)
            {
                Array[i] = sc.nextInt();
            }
        int Result = binary_search(Array, Key, 0, Array.length - 1);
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
    public static int binary_search(int[] Array, int Key, int Low, int High)
    {
        if (Low <= High) 
            {
                int Mid = (Low + High) / 2;
                if (Array[Mid] == Key)
                    {
                        return Mid;
                    }
                else if (Array[Mid] > Key)
                    {
                        return binary_search(Array, Key, Low, Mid - 1);
                    }
                else
                    {
                        return binary_search(Array, Key, Mid + 1, High);
                    }
            }
        return -1;
    }
}