import java.util.*;
import java.io.*;
//Zahid Mannan
//1/20/2026
//CSE 123
//TA: Kuhu
//P0

public class Substitution extends Cipher
{
    private String encoding;

    public Substitution()
    {
        this.encoding = null;
    }

    public Substitution(String encoding)
    {
       
        checkEncoding(encoding);
        this.encoding = encoding;
    }

    public void setEncoding(String encoding)
    {
        checkEncoding(encoding);
        this.encoding = encoding;
    }

    public String encrypt(String ogString)
    {
        if (ogString == null)
        {
            throw new IllegalArgumentException();
        }
        if(this.encoding == null)
        {
            throw new IllegalStateException();
        }
        String encryptedString = "";
        for (int i = 0; i < ogString.length(); i++)
        {
            char currentChar = ogString.charAt(i);
            int indexOfChar = Cipher.VALID_CHARS.indexOf(currentChar);
            char charBeingAdded = this.encoding.charAt(indexOfChar);

            encryptedString += charBeingAdded;
        }

        return encryptedString;
    }

    public String decrypt (String encryptedString)
    {
        if (encryptedString == null)
        {
            throw new IllegalArgumentException();
        }
        if(this.encoding == null)
        {
            throw new IllegalStateException();
        }
        String decryptedString = "";
        for (int i = 0; i < encryptedString.length(); i++)
        {
            char currentChar = encryptedString.charAt(i);
            int indexOfChar = this.encoding.indexOf(currentChar);
            char charBeingAdded = Cipher.VALID_CHARS.charAt(indexOfChar);

            decryptedString += charBeingAdded;
        }

        return decryptedString;
    }

    public void checkEncoding(String encoding)
    {
        if (encoding == null || encoding.length() != Cipher.VALID_CHARS.length())
        {
            throw new IllegalArgumentException();
        }
        HashSet<Character> charSet = new HashSet<>();
        for (int i = 0; i < encoding.length(); i++)
        {
            char currentChar = encoding.charAt(i);
            if (!isCharValid(currentChar))
            {
                throw new IllegalArgumentException();
            }
            charSet.add(currentChar);
        }
        if(charSet.size() != encoding.length())
        {
            throw new IllegalArgumentException();
        }
    }
}
