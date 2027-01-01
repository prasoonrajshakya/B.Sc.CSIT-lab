import java.util.Scanner;

public class railfence {

    // Encryption
    static String encrypt(String text, int rails) {

        char[][] matrix = new char[rails][text.length()];

        // Initialize matrix
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < text.length(); j++) {
                matrix[i][j] = '\n';
            }
        }

        int row = 0;
        int direction = 1;

        // Arrange characters in zigzag pattern
        for (int col = 0; col < text.length(); col++) {

            matrix[row][col] = text.charAt(col);

            if (row == 0)
                direction = 1;
            else if (row == rails - 1)
                direction = -1;

            row += direction;
        }

        // Read row by row
        String result = "";

        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < text.length(); j++) {

                if (matrix[i][j] != '\n') {
                    result += matrix[i][j];
                }
            }
        }

        return result;
    }

    // Decryption
    static String decrypt(String text, int rails) {

        char[][] matrix = new char[rails][text.length()];

        // Initialize matrix
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < text.length(); j++) {
                matrix[i][j] = '\n';
            }
        }

        int row = 0;
        int direction = 1;

        // Mark zigzag positions
        for (int col = 0; col < text.length(); col++) {

            matrix[row][col] = '*';

            if (row == 0)
                direction = 1;
            else if (row == rails - 1)
                direction = -1;

            row += direction;
        }

        // Fill matrix row by row
        int index = 0;

        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < text.length(); j++) {

                if (matrix[i][j] == '*') {
                    matrix[i][j] = text.charAt(index++);
                }
            }
        }

        // Read characters in zigzag order
        String result = "";

        row = 0;
        direction = 1;

        for (int col = 0; col < text.length(); col++) {

            result += matrix[row][col];

            if (row == 0)
                direction = 1;
            else if (row == rails - 1)
                direction = -1;

            row += direction;
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Prasoon Raj Shakya - 024bscit028");

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine().replaceAll("\\s+", "");

        System.out.print("Enter number of rails: ");
        int rails = sc.nextInt();

        if (rails < 2 || rails > text.length()) {
            System.out.println("Invalid number of rails.");
            sc.close();
            return;
        }

        String encrypted = encrypt(text, rails);

        System.out.println("Encrypted text: " + encrypted);

        String decrypted = decrypt(encrypted, rails);

        System.out.println("Decrypted text: " + decrypted);

        sc.close();
    }
}
