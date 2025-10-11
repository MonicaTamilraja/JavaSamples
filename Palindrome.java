
public class Palindrome{
    //to check whether num is palindrome or not

    public static void main(String[] args) {
        int num=121,original=num,reversed=0;
       System.out.println("The original number is "+num);

        while(num!=0) {
            int digit = num %10;//extracts last digit
            reversed=reversed*10+digit;//code for reversing number
            num=num/10;
        }
        original=reversed;
        System.out.println("Reversed number of original num is "+original);



        }
    }
    /* Output:
    Reversed number of original num is 121

Process finished with exit code 0
     */
