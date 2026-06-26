import java.util.Scanner;

public class main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Secret Message: ");
        String message = sc.nextLine();

        String encrypted = AESUtil.encrypt(message);

        System.out.println("Encrypted Message:");
        System.out.println(encrypted);

        VideoSteganography.hideMessage(encrypted);

        String extracted = VideoSteganography.extractMessage();

        String decrypted = AESUtil.decrypt(extracted);

        System.out.println("Recovered Message:");
        System.out.println(decrypted);

        sc.close();
    }
}