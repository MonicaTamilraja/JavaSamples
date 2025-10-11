public class ReverseString {
    public static void main(String[] args) {
        String str="Java programming language",reversed=" ";
        for(int i=str.length()-1;i>=0;i--) {//to reverse string concept
            char ch = str.charAt(i);//loop through each characters in string
            reversed +=ch;
        }
        System.out.println("The reverse string of "+str+" is "+reversed);
    }
}
/* Output:

The reverse string of Java programming language is  egaugnal gnimmargorp avaJ

Process finished with exit code 0
 */