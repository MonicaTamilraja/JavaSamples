public class ReverseArray {
    public static void main(String[] args)
    {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
   int rev;

        System.out.println("The reverse element of given array is " );
        for(int i=arr.length-1;i>=0;i--) {
            rev = arr[i];
 System.out.println(arr[i]+" ");
        }

    }
}
/* Output:
The reverse element of given array is
10
9
8
7
6
5
4
3
2
1

Process finished with exit code 0
 */
