package com.aibrowser.runtime;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ei {
    public final KeyStore a;

    public ei() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        this.a = keyStore;
    }

    public final byte[] a(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        str.getClass();
        List listB0 = j06.B0(str2, new String[]{"."}, 2);
        if (listB0.size() != 2) {
            lw.n("Invalid connector credential payload.");
            return null;
        }
        byte[] bArrDecode = Base64.decode((String) listB0.get(0), 2);
        byte[] bArrDecode2 = Base64.decode((String) listB0.get(1), 2);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, c(), new GCMParameterSpec(128, bArrDecode));
        cipher.updateAAD(q06.T("AI_BROWSER_SEARCH_CONNECTOR_V1:".concat(str)));
        byte[] bArrDoFinal = cipher.doFinal(bArrDecode2);
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    public final String b(String str, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        str.getClass();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, c());
        cipher.updateAAD(q06.T("AI_BROWSER_SEARCH_CONNECTOR_V1:".concat(str)));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        return Base64.encodeToString(cipher.getIV(), 2) + "." + Base64.encodeToString(bArrDoFinal, 2);
    }

    public final synchronized SecretKey c() {
        Key key = this.a.getKey("ai_browser_search_connector_credentials_v1", null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("ai_browser_search_connector_credentials_v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(true).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }
}
