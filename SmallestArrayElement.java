public class SmallestArrayElement {
    public static void main(String[] args)
    {
        int[]arr={5,2,9,1,0};
        int min=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<min){
                min=arr[i];
                System.out.println("The minimum number of given array element is "+min);

            }
        }
    }
}
/* Output:
The minimum number of given array element is 0

Process finished with exit code 0
 */
