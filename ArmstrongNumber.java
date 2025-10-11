public class ArmstrongNumber {
    public static void main(String[] args) {
        int num=153,temp=num,sum=0;
        while(temp!=0)
        {
            int digit=temp%10;
            sum+=digit*digit*digit;
            temp/=10;
        }
        System.out.print("The given number is") ; System.out.print( (num ==sum)?"Armstrong":"Notarmstrong");
    }
}
//OUTPUT:The given number isArmstrong
//Process finished with exit code 0