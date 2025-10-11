public class SumOfDigits {
    public static void main(String[] args) {
        int n=1234,sum=0;
        while(n!=0)
        {
            int digit=n%10;
            sum+=digit;
            n/=10;
        }
        System.out.println("The sum of digits of given number is "+sum);
    }
}
/* Output:

The sum of digits of given number is 10

Process finished with exit code 0
 */
