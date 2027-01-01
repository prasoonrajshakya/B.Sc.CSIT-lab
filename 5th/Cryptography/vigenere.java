
import java.util.Scanner;

public class vigenere{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Prasoon Raj Shakya - 024bscit028");

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().toUpperCase();

        System.out.print("Enter key: ");
        String key = sc.nextLine().toUpperCase();

        String encrypted = "";
        String decrypted = "";

        for (int i = 0; i < text.length(); i++) {

            char p = text.charAt(i);
            char k = key.charAt(i % key.length());

            int c = (p - 'A' + k - 'A') % 26;

            encrypted += (char) (c + 'A');
        }

        System.out.println("Encrypted text: " + encrypted);

        for (int i = 0; i < encrypted.length(); i++) {

            int c = encrypted.charAt(i) - 'A';
            int k = key.charAt(i % key.length()) - 'A';

            int p = (c - k + 26) % 26;

            decrypted += (char) (p + 'A');
        }

        System.out.println("Decrypted text: " + decrypted);

        sc.close();
    }
}
