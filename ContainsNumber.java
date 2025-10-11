public class ContainsNumber {
    public static void main(String[] args)
    {
        int[] arr2 = {1,2,3,4}; int y=3; boolean i=false;
        for(int n: arr2){ if(n==y){i=true; break;} }
        System.out.println("THE GIVEN ELEMENT IN ARRAY PRESENT IS "+i);

    }
}
//Output:THE GIVEN ELEMENT IN ARRAY PRESENT IS true
//
//Process finished with exit code 0
