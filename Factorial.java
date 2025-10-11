public class Factorial {
    public static void main(String[] args) {
        int n = 5, fact = 1;//variable initialization for factorial calculation
        for (int i = 1; i <= n; i++) {//loop for factorial number
            fact*=i;
        }
        System.out.println("The factorial of "+n+" is "+fact);
    }
}
//Output:The factorial of 5 is 120
//
//Process finished with exit code 0