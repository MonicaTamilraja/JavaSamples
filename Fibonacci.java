public class Fibonacci {
    public static void main(String[] args) {
        int n = 7, a = 0, b = 1;
        System.out.print(a + " " + b+ " ");
        for (int i = 1; i <= n; i++) {
            int c = a + b;
            System.out.println(c+" ");
            a = b;
            b = c;

        }

    }
}
/*Output:0 1 1
2
3
5
8
13
21

Process finished with exit code 0 */