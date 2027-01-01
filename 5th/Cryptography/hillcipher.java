import java.util.Scanner;

public class hillcipher {

    static int[][] key = {
        {2, 1},
        {1, 4}
    };

    // Encryption
    static String encrypt(String text) {
        text = text.toUpperCase().replaceAll("[^A-Z]", "");

        if (text.length() % 2 != 0) {
            text += "X";
        }

        String result = "";

        for (int i = 0; i < text.length(); i += 2) {

            int a = text.charAt(i) - 'A';
            int b = text.charAt(i + 1) - 'A';

            int c1 = (a * key[0][0] +
                      b * key[1][0]) % 26;

            int c2 = (a * key[0][1] +
                      b * key[1][1]) % 26;

            result += (char) (c1 + 'A');
            result += (char) (c2 + 'A');
        }

        return result;
    }

    // Decryption
    static String decrypt(String text) {

        int det = (key[0][0] * key[1][1] -
                   key[0][1] * key[1][0]) % 26;

        det = (det + 26) % 26;

        int detInverse = -1;

        for (int i = 0; i < 26; i++) {
            if ((det * i) % 26 == 1) {
                detInverse = i;
                break;
            }
        }

        if (detInverse == -1) {
            return "Invalid key for decryption";
        }

        // Inverse of key matrix
        int[][] inverse = {
            {key[1][1], -key[0][1]},
            {-key[1][0], key[0][0]}
        };

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                inverse[i][j] =
                    ((inverse[i][j] * detInverse) % 26 + 26) % 26;
            }
        }

        String result = "";

        for (int i = 0; i < text.length(); i += 2) {

            int a = text.charAt(i) - 'A';
            int b = text.charAt(i + 1) - 'A';

            int c1 = (a * inverse[0][0] +
                      b * inverse[1][0]) % 26;

            int c2 = (a * inverse[0][1] +
                      b * inverse[1][1]) % 26;

            result += (char) (c1 + 'A');
            result += (char) (c2 + 'A');
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Prasoon Raj Shakya - 024bscit028");

        System.out.print("Enter plaintext: ");
        String plaintext = sc.nextLine();

        String encrypted = encrypt(plaintext);

        System.out.println("Encrypted text: " + encrypted);

        String decrypted = decrypt(encrypted);

        System.out.println("Decrypted text: " + decrypted);

        sc.close();
    }
}
