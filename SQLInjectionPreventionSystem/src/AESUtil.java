import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class AESUtil {

    private static SecretKey secretKey;

    static {
        try {
            KeyGenerator keyGenerator =
                    KeyGenerator.getInstance("AES");

            keyGenerator.init(256);

            secretKey = keyGenerator.generateKey();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String encrypt(String data)
            throws Exception {

        Cipher cipher =
                Cipher.getInstance("AES");

        cipher.init(
                Cipher.ENCRYPT_MODE,
                secretKey
        );

        byte[] encryptedData =
                cipher.doFinal(data.getBytes());

        return Base64.getEncoder()
                .encodeToString(encryptedData);
    }

    public static String decrypt(String encryptedData)
            throws Exception {

        Cipher cipher =
                Cipher.getInstance("AES");

        cipher.init(
                Cipher.DECRYPT_MODE,
                secretKey
        );

        byte[] decodedData =
                Base64.getDecoder()
                        .decode(encryptedData);

        return new String(
                cipher.doFinal(decodedData)
        );
    }
}