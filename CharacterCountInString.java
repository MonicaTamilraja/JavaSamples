

public class CharacterCountInString {
    public static void main(String[] args) {
        String str = "Banana";
        int count = 0;
        System.out.print("The count of given element in string is ");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a') {
                count++;
            }

        }
        System.out.print(count);
    }
}
//Output:The count of given element in string is 3
//Process finished with exit code 0