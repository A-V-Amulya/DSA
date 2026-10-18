import java.util.*;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), Key = sc.nextInt();
        int[] Array = new int[N];
        for (int i = 0; i < N; i ++)
            {
                Array[i] = sc.nextInt();
            }
        int Result = linear_search(Array, Key);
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
    public static int linear_search(int[] Array, int Key)
    {
        for (int i = 0; i < Array.length; i ++)
            {
                if (Array[i] == Key)
                    {
                        return i;
                    }
            }
        return -1;
    }
}