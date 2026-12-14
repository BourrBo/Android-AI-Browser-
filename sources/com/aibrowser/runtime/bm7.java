package com.aibrowser.runtime;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bm7 {
    public static final mv0 a = new mv0(910605206, false, new yv0((byte) 28));
    public static final mv0 b = new mv0(-1155322097, false, new xv0((byte) 17));
    public static final mv0 c = new mv0(-1494253690, false, new xv0((byte) 18));

    public static boolean a(byte[] bArr, String str, String str2) {
        Object a65Var;
        str.getClass();
        str2.getClass();
        try {
            Base64.Decoder decoder = Base64.getDecoder();
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(decoder.decode(str2)));
            Signature signature = Signature.getInstance("Ed25519");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bArr);
            a65Var = Boolean.valueOf(signature.verify(decoder.decode(str)));
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Object obj = Boolean.FALSE;
        if (a65Var instanceof a65) {
            a65Var = obj;
        }
        return ((Boolean) a65Var).booleanValue();
    }
}
