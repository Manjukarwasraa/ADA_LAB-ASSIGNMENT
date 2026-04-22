import java.util.*;

public class NaiveStringMatching {

    public static void search(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        System.out.println("Pattern found at index:");

        boolean found = false;

        // Slide pattern over text
        for(int i = 0; i <= n - m; i++) {

            int j;

            for(j = 0; j < m; j++) {
                if(text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }

            // If full match
            if(j == m) {
                System.out.println(i);
                found = true;
            }
        }

        if(!found) {
            System.out.println("No match found");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter pattern: ");
        String pattern = sc.nextLine();

        search(text, pattern);

        sc.close();
    }
}