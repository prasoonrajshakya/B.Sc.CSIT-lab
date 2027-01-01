
import java.util.Scanner;

public class playfair {

    static char[][] matrix = new char[5][5];

    // Generate 5x5 key matrix
    static void generateMatrix(String key) {
        System.out.println("Prasoon Raj Shakya - 024bscit028");

        key = key.toUpperCase().replace('J', 'I');

        String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        String used = "";

        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);

            if (alphabet.indexOf(ch) != -1 &&
                used.indexOf(ch) == -1) {
                used += ch;
            }
        }

        for (int i = 0; i < alphabet.length(); i++) {
            char ch = alphabet.charAt(i);

            if (used.indexOf(ch) == -1) {
                used += ch;
            }
        }

        int k = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matrix[i][j] = used.charAt(k++);
            }
        }
    }

    // Find position of a character
    static int[] findPosition(char ch) {

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                if (matrix[i][j] == ch) {
                    return new int[]{i, j};
                }
            }
        }

        return null;
    }

    // Prepare plaintext into pairs
    static String prepareText(String text) {

        text = text.toUpperCase()
                   .replaceAll("[^A-Z]", "")
                   .replace('J', 'I');

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char a = text.charAt(i);

            if (i + 1 < text.length()) {

                char b = text.charAt(i + 1);

                if (a == b) {
                    result += a;
                    result += 'X';
                } else {
                    result += a;
                    result += b;
                    i++;
                }

            } else {
                result += a;
                result += 'X';
            }
        }

        return result;
    }

    // Encryption and decryption
    static String process(String text, int mode) {

        String result = "";

        for (int i = 0; i < text.length(); i += 2) {

            char a = text.charAt(i);
            char b = text.charAt(i + 1);

            int[] p1 = findPosition(a);
            int[] p2 = findPosition(b);

            int r1 = p1[0], c1 = p1[1];
            int r2 = p2[0], c2 = p2[1];

            if (r1 == r2) {

                result += matrix[r1][(c1 + mode + 5) % 5];
                result += matrix[r2][(c2 + mode + 5) % 5];

            } else if (c1 == c2) {

                result += matrix[(r1 + mode + 5) % 5][c1];
                result += matrix[(r2 + mode + 5) % 5][c2];

            } else {

                result += matrix[r1][c2];
                result += matrix[r2][c1];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter key: ");
        String key = sc.nextLine();

        generateMatrix(key);

        System.out.println("\nKey Matrix:");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("\nEnter plaintext: ");
        String plaintext = sc.nextLine();

        String prepared = prepareText(plaintext);

        String encrypted = process(prepared, 1);

        String decrypted = process(encrypted, -1);

        System.out.println("\nPrepared text: " + prepared);
        System.out.println("Encrypted text: " + encrypted);
        System.out.println("Decrypted text: " + decrypted);

        sc.close();
    }
}
