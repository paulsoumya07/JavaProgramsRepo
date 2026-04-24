
//Brute Force Method
import java.util.Scanner;
public class MaxSubarray {
    public static int SubArraySum(int[] nums) {
        int len = nums.length;
        if(len == 1)
        {
            return nums[0];
        }
        int sum;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<len; i++)
        {
            sum = 0;
            for(int j=i; j<len; j++)
            {
                sum = sum + nums[j];
                if(sum>max)
                {
                    max = sum;
                }
            }
        }
        return max;
        
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The size of the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the elements in array: ");
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }
        int a = MaxSubarray.SubArraySum(arr);
        System.out.println(a);
        sc.close();
    }
}

//Using kadanes Algo(more accurate)
/* class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int max = Integer.MIN_VALUE, sum = 0;
        
        for(int i=0;i<n;i++){
            sum += nums[i];
            max = Math.max(sum,max);
            
            if(sum<0) sum = 0;
        }
        
        return max;
    }
} */
