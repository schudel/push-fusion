package com.pushfusion.core.utilities;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class EncryptionHelper {
	public static String getEncryptedPassword(String unencryptedPassword)
	{
		String encryptedPassword = "";
		String salt = "LongStringForExtraSecurityMXYhosTXVfAUnAajEca2";
         
        MessageDigest messageDigest=null;
        try {
            messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update((unencryptedPassword+salt).getBytes());
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        encryptedPassword = (new BigInteger(messageDigest.digest())).toString(16);
		return encryptedPassword;
	}
}
