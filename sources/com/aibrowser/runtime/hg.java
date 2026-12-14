package com.aibrowser.runtime;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hg {
    public final KeyStore a;

    public hg() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        this.a = keyStore;
    }

    public final char[] a(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, c(), new GCMParameterSpec(128, bArr2));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        try {
            bArrDoFinal.getClass();
            char[] charArray = q06.S(bArrDoFinal).toCharArray();
            charArray.getClass();
            return charArray;
        } finally {
            bArrDoFinal.getClass();
            Arrays.fill(bArrDoFinal, 0, bArrDoFinal.length, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ba1 b(char[] cArr) {
        byte[] bArrT = q06.T(new String(cArr));
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, c());
            byte[] bArrDoFinal = cipher.doFinal(bArrT);
            bArrDoFinal.getClass();
            byte[] iv = cipher.getIV();
            iv.getClass();
            return new ba1(bArrDoFinal, Arrays.copyOf(iv, iv.length), (byte) 7);
        } finally {
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            Arrays.fill(cArr, 0, cArr.length, (char) 0);
        }
    }

    public final synchronized SecretKey c() {
        Key key = this.a.getKey("ai_browser_password_vault_v1", null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("ai_browser_password_vault_v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }
}
