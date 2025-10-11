public class DisplayEvenNumbers {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,20,45,60,80,100};
        System.out.print("The even numbers in given array are: ");
        for(int n:arr)
        {
            if(n%2==0){
                System.out.print(n+" ");
            }
        }
    }
    }

//Output:The even numbers in given array are: 2 4 6 8 20 60 80 100
//Process finished with exit code 0