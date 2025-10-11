public class CountVowels
{
    public static void main(String[] args) {
        String str = "Learning is an great habit to become Success in life";
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch =Character.toLowerCase(str.charAt(i));
            if ( ch == 'a' || ch== 'e' || ch=='i' ||ch== 'o' || ch=='u')//compare vowels characters to string
                {
                count ++;

            }
            System.out.println("The vowels count in string is "+count);

        }
    }



}
//Output:The vowels count in string is 18
//
//Process finished with exit code 0
