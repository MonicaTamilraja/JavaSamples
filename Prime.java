public class Prime {

    public static void main(String[] args) {
        int n = 9;
        boolean isPrime = true;

        if(n<=1)//0 and 1 re not prime
        {
            isPrime=false;
        }else {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                System.out.println("The number is not prime");
                break;
            }else
                System.out.println(isPrime=true);
        }
            System.out.println("The given" + n + " prime number is " + isPrime);


        }}
    }
/* Output:
The number is not prime
The given9 prime number is false

Process finished with exit code 0
 */
