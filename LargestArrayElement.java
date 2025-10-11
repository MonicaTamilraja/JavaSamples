public class LargestArrayElement {
    public static void main(String[] args)
    {
        int[] arr={5,2,9,1,45,50};
        int max=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max) {
                max=arr[i];
                System.out.println("The maximum number of given array element is "+max);
            }
        }

    }
}
/*Output:The maximum number of given array element is 50

Process finished with exit code 0 */