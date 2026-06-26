public class Video {
    private static String hiddenData;
   

    public static void hideMessage(String encryptedMessage) {
        hiddenData = encryptedMessage;
        System.out.println("Message Hidden Successfully in Vedio");
    }

    
    public static String extractMessage() {
       return hiddenData;
    }
}