public class LargestNumber {
    public static void main(String[] args) {
        int a = 10, b = 20, c = 5;
        int sum=((a>b)?((a>c)?a:c):(b>c?b:c));
        System.out.println("The Largest Number of three number is "+sum);


    }
}
/* Output:The Largest Number of three number is 20

Process finished with exit code 0 */
