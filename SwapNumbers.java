public class SwapNumbers {
    public static void main(String[] args) {
        int a=5,b=10;
        System.out.println("Before swapping of a and b is "+a +" "+b);
        //swap formula
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping of a and b is "+a +" "+b);
    }
}
/*Output:
Before swapping of a and b is 5 10
After swapping of a and b is 10 5

Process finished with exit code 0

 */