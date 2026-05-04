import java.util.*;
import java.io.*;
//Zahid Mannan
//1/20/2026
//CSE 123
//TA: Kuhu
//P0

public class CaesarShift extends Substitution
{

    public CaesarShift(int shift)
    {
        if (shift < 0)
        {
            throw new IllegalArgumentException();
        }  

        String shiftedCipher =  new String(Cipher.VALID_CHARS);
        for (int i = 0; i < shift; i++)
        {
            char firstChar = shiftedCipher.charAt(0);
            shiftedCipher = shiftedCipher.substring(1,shiftedCipher.length());
            shiftedCipher += firstChar;
        }
        super(shiftedCipher);
    }

    
}  
