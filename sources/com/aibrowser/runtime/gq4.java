package com.aibrowser.runtime;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gq4 {
    public static final byte[] a = q06.T("AIBKP001");

    public static byte[] a(byte[] bArr, char[] cArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int length = bArr.length;
        byte[] bArr2 = a;
        if (length < bArr2.length + 44) {
            lw.n("The selected file is not an AI Browser backup.");
            return null;
        }
        if (!Arrays.equals(ix.B0(bArr, 0, bArr2.length), bArr2)) {
            lw.n("The selected file is not an AI Browser backup.");
            return null;
        }
        int length2 = bArr2.length;
        int i = length2 + 16;
        int i2 = length2 + 28;
        byte[] bArrB0 = ix.B0(bArr, length2, i);
        byte[] bArrB1 = ix.B0(bArr, i, i2);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, b(bArrB0, cArr), new GCMParameterSpec(128, bArrB1));
        cipher.updateAAD(bArr2);
        byte[] bArrDoFinal = cipher.doFinal(bArr, i2, bArr.length - i2);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    public static SecretKeySpec b(byte[] bArr, char[] cArr) {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, 310000, 256);
        try {
            byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded();
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(encoded, "AES");
                encoded.getClass();
                Arrays.fill(encoded, 0, encoded.length, (byte) 0);
                pBEKeySpec.clearPassword();
                return secretKeySpec;
            } catch (Throwable th) {
                encoded.getClass();
                Arrays.fill(encoded, 0, encoded.length, (byte) 0);
                throw th;
            }
        } catch (Throwable th2) {
            pBEKeySpec.clearPassword();
            throw th2;
        }
    }

    public static byte[] c(byte[] bArr, char[] cArr, SecureRandom secureRandom) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[16];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = new byte[12];
        secureRandom.nextBytes(bArr3);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, b(bArr2, cArr), new GCMParameterSpec(128, bArr3));
        byte[] bArr4 = a;
        cipher.updateAAD(bArr4);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArrU0 = ix.U0(ix.U0(bArr4, bArr2), bArr3);
        bArrDoFinal.getClass();
        return ix.U0(bArrU0, bArrDoFinal);
    }
}
