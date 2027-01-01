import java.util.Scanner;

public class caesar {
    public static String Encrypt(String str, int key) {
        StringBuilder result= new StringBuilder();
        
        for (int i=0; i<str.length(); i++){
            char c= str.charAt(i);

            if(c>='a' && c<='z'){
                result.append((char) ((c-'a'+key)%26+'a'));
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String Decrypt(String cipher, int key){
        StringBuilder result = new StringBuilder();
        for (int i = 0; i<cipher.length(); i++){
            char c = cipher.charAt(i);

            if(c>='a' && c<='z'){
                result.append((char) ((((c-'a'-key)%26+26)%26)+'a'));
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }
    
    public static void main(String[] args) {
        System.out.println("Prasoon Raj Shakya - 024bscit028");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter shift: ");
        int key = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Enter plaintext: ");
        String str = sc.nextLine().toLowerCase();

        String cipher = Encrypt(str, key);
        System.out.println("Ciphertext: " + cipher);
        System.out.println("Plaintext: " + Decrypt(cipher, key));

        sc.close();
    }
}
