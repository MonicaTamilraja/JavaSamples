public class StringPalindrome {
    public static void main(String[] args) {

        String s="MADAM", rev="";
        for(int i=s.length()-1;i>=0;i--)
        {
            rev+=s.charAt(i);
        }
        System.out.println("Reversed element is:"+rev);
        System.out.println(s.equals(rev)?"palindrome":"not palindrome");

        String y="J A V A";//remove whitespace concept
        String result=y.replace(" ","");
        System.out.println(result);

    }
}
/* Output:
Reversed element is:MADAM
palindrome
JAVA
 */