import java.util.*;
import java.io.*;
//Zahid Mannan
//1/20/2026
//CSE 123
//TA: Kuhu
//P0

public class CaesarKey extends Substitution
{
    public CaesarKey(String key)
    {
        if (key == null)
        {
            throw new IllegalArgumentException();
        }
        HashSet<Character> charSet = new HashSet<>();
        for (int i = 0; i < key.length(); i++)
        {
            char currentChar = key.charAt(i);
            if (!isCharValid(currentChar))
            {
                throw new IllegalArgumentException();
            }
            charSet.add(currentChar);
        }
        if(charSet.size() != key.length())
        {
            throw new IllegalArgumentException();
        }
        String result = key;
        for(int i = 0; i < Cipher.VALID_CHARS.length(); i++)
        {
            if (!charSet.contains(Cipher.VALID_CHARS.charAt(i)))
            {
                result = result + Cipher.VALID_CHARS.charAt(i);
            }
        }
        
        super(result);
    }

}

