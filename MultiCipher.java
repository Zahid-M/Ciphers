import java.util.*;
import java.io.*;
//Zahid Mannan
//1/20/2026
//CSE 123
//TA: Kuhu
//P0

public class MultiCipher extends Cipher
{
    private List<Cipher> ciphers;

    public MultiCipher(List<Cipher> ciphers)
    {
        if (ciphers == null)
        {
            throw new IllegalArgumentException();
        }
        this.ciphers = ciphers;

    }

    public String encrypt(String ogString)
    {
        if (ogString == null)
        {
            throw new IllegalArgumentException();
        }
        String encryptedString = ogString;
        for (Cipher cipher : ciphers)
        {
            encryptedString = cipher.encrypt(encryptedString);
        }
        return encryptedString;
    }
    
    public String decrypt(String encryptedString)
    {
        if (encryptedString == null)
        {
            throw new IllegalArgumentException();
        }
        String ogString = encryptedString;
        for (int i = ciphers.size() - 1; i >= 0; i--)
        {
            ogString = ciphers.get(i).decrypt(ogString);
        }
        return ogString;
    }

}
