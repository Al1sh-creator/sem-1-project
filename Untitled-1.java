import java.util.*;
class main{
    static int mini(int[] a,int n)
    {
        int min=a[0];
        for(int i=0,i<n,i++)
        {
            if(a[i]<min)
            {
                min=a[i];
            }
        }
        return min;
    }
    static int max(int[] a,int n)
    {
        int max=a[0];
        for(int i=0;i<n,i++)
        {
            if(a[i]>max)
            {
                max=a[i];
            }
        }
        return max;
    }
    public static void main(String[] args)
    {
        int[] arr={1,2,3,4,5};
        int n=a.length;
        System.out.println("Minimum element is"+mini(arr,n));
        System.out.println("Maximum element is"+max(arr,n));
    }
}
