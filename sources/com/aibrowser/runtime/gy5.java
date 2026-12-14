package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gy5 extends ij5 {
    public static final byte[] k = {40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 78, 86, -1, -6, 1, 8, 46, 46, 0, -74, -48, 104, 62, -128, 47, 12, -87, -2, 100, 83, 105, 122};
    public static final String[] l = {"SHA-256", "SHA-384", "SHA-512"};

    public gy5(fy5 fy5Var) {
        throw null;
    }

    public static byte[] i(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i, byte[] bArr6, int i2, int i3, boolean z, boolean z2) throws IOException {
        byte[] bArrK;
        if (i2 == 6 || i2 == 5) {
            if (z2) {
                if (bArr4 == null) {
                    lw.u("/Encrypt/OE entry is missing");
                    return null;
                }
                byte[] bArr7 = new byte[8];
                System.arraycopy(bArr2, 40, bArr7, 0, 8);
                bArrK = i2 == 5 ? k(bArr, bArr7, bArr3) : j(bArr, bArr7, bArr3);
            } else {
                if (bArr5 == null) {
                    lw.u("/Encrypt/UE entry is missing");
                    return null;
                }
                byte[] bArr8 = new byte[8];
                System.arraycopy(bArr3, 40, bArr8, 0, 8);
                bArrK = i2 == 5 ? k(bArr, bArr8, null) : j(bArr, bArr8, null);
                bArr4 = bArr5;
            }
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                cipher.init(2, new SecretKeySpec(bArrK, "AES"), new IvParameterSpec(new byte[16]));
                return cipher.doFinal(bArr4);
            } catch (GeneralSecurityException e) {
                n();
                throw new IOException(e);
            }
        }
        byte[] bArr9 = new byte[32];
        int iMin = Math.min(bArr.length, 32);
        System.arraycopy(bArr, 0, bArr9, 0, iMin);
        System.arraycopy(k, 0, bArr9, iMin, 32 - iMin);
        MessageDigest messageDigestA = sq8.a();
        messageDigestA.update(bArr9);
        messageDigestA.update(bArr2);
        messageDigestA.update((byte) i);
        messageDigestA.update((byte) (i >>> 8));
        messageDigestA.update((byte) (i >>> 16));
        messageDigestA.update((byte) (i >>> 24));
        messageDigestA.update(bArr6);
        if (i2 == 4 && !z) {
            messageDigestA.update(new byte[]{-1, -1, -1, -1});
        }
        byte[] bArrDigest = messageDigestA.digest();
        if (i2 == 3 || i2 == 4) {
            for (int i4 = 0; i4 < 50; i4++) {
                messageDigestA.update(bArrDigest, 0, i3);
                bArrDigest = messageDigestA.digest();
            }
        }
        byte[] bArr10 = new byte[i3];
        System.arraycopy(bArrDigest, 0, bArr10, 0, i3);
        return bArr10;
    }

    public static byte[] j(byte[] bArr, byte[] bArr2, byte[] bArr3) throws IOException {
        byte[] bArrDoFinal = null;
        if (bArr3 == null) {
            bArr3 = new byte[0];
        } else {
            if (bArr3.length < 48) {
                lw.u("Bad U length");
                return null;
            }
            if (bArr3.length > 48) {
                byte[] bArr4 = new byte[48];
                System.arraycopy(bArr3, 0, bArr4, 0, 48);
                bArr3 = bArr4;
            }
        }
        if (bArr.length > 127) {
            byte[] bArr5 = new byte[127];
            System.arraycopy(bArr, 0, bArr5, 0, 127);
            bArr = bArr5;
        }
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr6, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr6, bArr.length + bArr2.length, bArr3.length);
        try {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr6);
                int i = 0;
                while (true) {
                    if (i >= 64 && (bArrDoFinal[bArrDoFinal.length - 1] & 255) <= i - 32) {
                        break;
                    }
                    byte[] bArr7 = bArr3.length >= 48 ? new byte[(bArr.length + bArrDigest.length + 48) * 64] : new byte[(bArr.length + bArrDigest.length) * 64];
                    int length = 0;
                    for (int i2 = 0; i2 < 64; i2++) {
                        System.arraycopy(bArr, 0, bArr7, length, bArr.length);
                        int length2 = length + bArr.length;
                        System.arraycopy(bArrDigest, 0, bArr7, length2, bArrDigest.length);
                        length = length2 + bArrDigest.length;
                        if (bArr3.length >= 48) {
                            System.arraycopy(bArr3, 0, bArr7, length, 48);
                            length += 48;
                        }
                    }
                    byte[] bArr8 = new byte[16];
                    byte[] bArr9 = new byte[16];
                    System.arraycopy(bArrDigest, 0, bArr8, 0, 16);
                    System.arraycopy(bArrDigest, 16, bArr9, 0, 16);
                    Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
                    cipher.init(1, new SecretKeySpec(bArr8, "AES"), new IvParameterSpec(bArr9));
                    bArrDoFinal = cipher.doFinal(bArr7);
                    byte[] bArr10 = new byte[16];
                    System.arraycopy(bArrDoFinal, 0, bArr10, 0, 16);
                    bArrDigest = MessageDigest.getInstance(l[new BigInteger(1, bArr10).mod(new BigInteger("3")).intValue()]).digest(bArrDoFinal);
                    i++;
                }
                if (bArrDigest.length <= 32) {
                    return bArrDigest;
                }
                byte[] bArr11 = new byte[32];
                System.arraycopy(bArrDigest, 0, bArr11, 0, 32);
                return bArr11;
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        } catch (GeneralSecurityException e2) {
            n();
            throw new IOException(e2);
        }
    }

    public static byte[] k(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            messageDigest.update(bArr2);
            return bArr3 == null ? messageDigest.digest() : messageDigest.digest(bArr3);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static void n() {
        try {
            if (Cipher.getMaxAllowedKeyLength("AES") != Integer.MAX_VALUE) {
                Log.w("PdfBox-Android", "JCE unlimited strength jurisdiction policy files are not installed");
            }
        } catch (NoSuchAlgorithmException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:301:0x0399  */
    /* JADX WARN: Code duplicated, block: B:305:0x03a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:309:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:310:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:313:0x03ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:315:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:318:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:334:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:339:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:343:0x041e  */
    /* JADX WARN: Code duplicated, block: B:345:0x0422  */
    /* JADX WARN: Code duplicated, block: B:348:0x0435  */
    /* JADX WARN: Code duplicated, block: B:350:0x0440  */
    /* JADX WARN: Code duplicated, block: B:351:0x0445  */
    /* JADX WARN: Code duplicated, block: B:355:0x0456  */
    /* JADX WARN: Code duplicated, block: B:357:0x0468  */
    /* JADX WARN: Code duplicated, block: B:360:0x0470  */
    /* JADX WARN: Code duplicated, block: B:363:0x0477  */
    /* JADX WARN: Code duplicated, block: B:366:0x047e  */
    /* JADX WARN: Code duplicated, block: B:369:0x0487  */
    /* JADX WARN: Code duplicated, block: B:372:0x048f  */
    /* JADX WARN: Code duplicated, block: B:375:0x0496  */
    /* JADX WARN: Code duplicated, block: B:382:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:385:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:387:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:393:0x0539 A[Catch: GeneralSecurityException -> 0x05c3, TryCatch #0 {GeneralSecurityException -> 0x05c3, blocks: (B:391:0x051c, B:393:0x0539, B:395:0x053d, B:397:0x0547, B:399:0x054d, B:404:0x055d, B:406:0x0579, B:408:0x05af, B:413:0x05bd, B:411:0x05b7, B:403:0x0557), top: B:424:0x051c }] */
    /* JADX WARN: Code duplicated, block: B:394:0x053c  */
    /* JADX WARN: Code duplicated, block: B:403:0x0557 A[Catch: GeneralSecurityException -> 0x05c3, TryCatch #0 {GeneralSecurityException -> 0x05c3, blocks: (B:391:0x051c, B:393:0x0539, B:395:0x053d, B:397:0x0547, B:399:0x054d, B:404:0x055d, B:406:0x0579, B:408:0x05af, B:413:0x05bd, B:411:0x05b7, B:403:0x0557), top: B:424:0x051c }] */
    /* JADX WARN: Code duplicated, block: B:406:0x0579 A[Catch: GeneralSecurityException -> 0x05c3, TryCatch #0 {GeneralSecurityException -> 0x05c3, blocks: (B:391:0x051c, B:393:0x0539, B:395:0x053d, B:397:0x0547, B:399:0x054d, B:404:0x055d, B:406:0x0579, B:408:0x05af, B:413:0x05bd, B:411:0x05b7, B:403:0x0557), top: B:424:0x051c }] */
    /* JADX WARN: Code duplicated, block: B:418:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:420:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:428:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x03c9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0169  */
    /* JADX WARN: Code duplicated, block: B:78:0x0174  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e  */
    /* JADX WARN: Code duplicated, block: B:85:0x018d  */
    /* JADX WARN: Failed to calculate best type for var: r14v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v6 ??, new type: char[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 ??, new type: char
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r14v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v6 ??, new type: char[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r14v6 char[]
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v6 char[], new type: char[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToForceImmutableTypes(FixTypesVisitor.java:946)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r15v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 ??, new type: char
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r15v9 char
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 char, new type: char
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToForceImmutableTypes(FixTypesVisitor.java:946)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Instruction removed from duplicated block: B:406:0x0579, please report this as an issue */
    @Override // com.aibrowser.runtime.ij5
    public final void h(v84 v84Var, rh0 rh0Var, cf8 cf8Var) throws IOException {
        j94 j94VarG;
        int i;
        int i2;
        byte[] bArr;
        byte[] bArr2;
        boolean zP;
        li0 li0Var;
        byte[] bArr3;
        li0 li0Var2;
        byte[] bArr4;
        li0 li0Var3;
        byte[] bArr5;
        li0 li0Var4;
        byte[] bArr6;
        byte[] bArr7;
        byte[] bArr8;
        int i3;
        Charset charset;
        byte[] bArr9;
        String str;
        byte[] bytes;
        byte[] bArr10;
        byte[] bArr11;
        int i4;
        byte[] bArr12;
        byte[] bArr13;
        int i5;
        byte[] bArrJ;
        boolean zEquals;
        byte[] bArr14;
        byte[] bArr15;
        int i6;
        char c;
        int i7;
        li0 li0Var5;
        byte[] bArr16;
        byte[] bArrDoFinal;
        int i8;
        vv1 vv1Var;
        byte[] bytes2;
        char[] charArray;
        int i9;
        int i10;
        int iCharCount;
        boolean z;
        boolean z2;
        boolean z3;
        int iCodePointAt;
        char c2;
        byte[] bArr17;
        byte directionality;
        boolean z4;
        boolean z5;
        char c3;
        if (!(cf8Var instanceof yx5)) {
            lw.u("Decryption material is not compatible with the document");
            return;
        }
        int iO = v84Var.o();
        vh0 vh0Var = v84Var.l;
        if (iO >= 4) {
            ci0 ci0Var = (ci0) vh0Var.l0(ci0.I4);
            if (ci0Var == null) {
                ci0Var = ci0.o2;
            }
            this.h = ci0Var;
            ci0 ci0Var2 = (ci0) vh0Var.l0(ci0.J4);
            if (ci0Var2 == null) {
                ci0Var2 = ci0.o2;
            }
            this.i = ci0Var2;
        }
        this.d = v84Var.p();
        String strNormalize = ((yx5) cf8Var).a;
        if (strNormalize == null) {
            strNormalize = "";
        }
        int iR0 = vh0Var.r0(ci0.K3, null, 0);
        int iR1 = vh0Var.r0(ci0.e4, null, 0);
        int iL = v84Var.o() == 1 ? 5 : v84Var.l() / 8;
        try {
            if ((v84Var.o() == 4 || v84Var.o() == 5) && (j94VarG = v84Var.g(ci0.G4)) != null) {
                ci0 ci0Var3 = (ci0) j94VarG.l.l0(ci0.t0);
                i = 8;
                if (ci0.s.equals(ci0Var3)) {
                    this.f = true;
                    if (!vh0Var.k.containsKey(ci0.M2) || (iL = v84Var.l() / 8) >= 16) {
                        iL = 16;
                    } else {
                        Log.w("PdfBox-Android", "Using " + iL + " bytes key length instead of 16 in AESV2 encryption?!");
                    }
                }
                if (ci0.t.equals(ci0Var3)) {
                    this.f = true;
                    if (!vh0Var.k.containsKey(ci0.M2) || (iL = v84Var.l() / 8) >= 32) {
                        i2 = 32;
                    } else {
                        Log.w("PdfBox-Android", "Using " + iL + " bytes key length instead of 32 in AESV3 encryption?!");
                    }
                }
                if (rh0Var != null || rh0Var.k.size() < 1) {
                    bArr = new byte[0];
                } else {
                    bArr = ((li0) rh0Var.j0(0)).k;
                }
                bArr2 = bArr;
                zP = v84Var.p();
                li0Var = (li0) vh0Var.l0(ci0.d5);
                if (li0Var != null) {
                    bArr3 = li0Var.k;
                } else {
                    bArr3 = null;
                }
                li0Var2 = (li0) vh0Var.l0(ci0.s3);
                if (li0Var2 != null) {
                    bArr4 = li0Var2.k;
                } else {
                    bArr4 = null;
                }
                Charset charset2 = go0.d;
                if (iR1 != 6 || iR1 == 5) {
                    Charset charset3 = go0.f;
                    li0Var3 = (li0) vh0Var.l0(ci0.e5);
                    if (li0Var3 != null) {
                        bArr5 = li0Var3.k;
                    } else {
                        bArr5 = null;
                    }
                    li0Var4 = (li0) vh0Var.l0(ci0.A3);
                    if (li0Var4 != null) {
                        bArr6 = li0Var4.k;
                    } else {
                        bArr6 = null;
                    }
                    bArr7 = bArr6;
                    bArr8 = bArr5;
                    i3 = 4;
                    charset = charset3;
                } else {
                    bArr7 = null;
                    bArr8 = null;
                    charset = charset2;
                    i3 = 4;
                }
                if (iR1 == 6) {
                    charArray = strNormalize.toCharArray();
                    for (i9 = 0; i9 < strNormalize.length(); i9++) {
                        if (ds7.a(strNormalize.charAt(i9))) {
                            charArray[i9] = r8;
                        }
                    }
                    int i11 = 0;
                    for (i10 = 0; i10 < strNormalize.length(); i10++) {
                        c3 = charArray[i10];
                        if (c3 == 173 && c3 != 847 && c3 != 6150 && c3 != 6155 && c3 != 6156 && c3 != 6157 && c3 != 8203 && c3 != 8204 && c3 != 8205 && c3 != 8288 && ((65024 > c3 || c3 > 65039) && c3 != 65279)) {
                            charArray[i11] = c3;
                            i11++;
                        }
                    }
                    strNormalize = Normalizer.normalize(CharBuffer.wrap(charArray, 0, i11), Normalizer.Form.NFKC);
                    iCharCount = 0;
                    z = false;
                    z2 = false;
                    z3 = false;
                    while (iCharCount < strNormalize.length()) {
                        iCodePointAt = strNormalize.codePointAt(iCharCount);
                        c2 = (char) iCodePointAt;
                        if (!ds7.a(c2)) {
                            bArr17 = bArr3;
                            if ((c2 >= 0 || c2 > 31) && c2 != 127 && ((128 > iCodePointAt || iCodePointAt > 159) && iCodePointAt != 1757 && iCodePointAt != 1807 && iCodePointAt != 6158 && iCodePointAt != 8204 && iCodePointAt != 8205 && iCodePointAt != 8232 && iCodePointAt != 8233 && iCodePointAt != 8288 && iCodePointAt != 8289 && iCodePointAt != 8290 && iCodePointAt != 8291 && ((8298 > iCodePointAt || iCodePointAt > 8303) && iCodePointAt != 65279 && ((65529 > iCodePointAt || iCodePointAt > 65532) && ((119155 > iCodePointAt || iCodePointAt > 119162) && ((57344 > iCodePointAt || iCodePointAt > 63743) && ((983040 > iCodePointAt || iCodePointAt > 1048573) && ((1048576 > iCodePointAt || iCodePointAt > 1114109) && ((64976 > iCodePointAt || iCodePointAt > 65007) && ((65534 > iCodePointAt || iCodePointAt > 65535) && ((131070 > iCodePointAt || iCodePointAt > 131071) && ((196606 > iCodePointAt || iCodePointAt > 196607) && ((262142 > iCodePointAt || iCodePointAt > 262143) && ((327678 > iCodePointAt || iCodePointAt > 327679) && ((393214 > iCodePointAt || iCodePointAt > 393215) && ((458750 > iCodePointAt || iCodePointAt > 458751) && ((524286 > iCodePointAt || iCodePointAt > 524287) && ((589822 > iCodePointAt || iCodePointAt > 589823) && ((655358 > iCodePointAt || iCodePointAt > 655359) && ((720894 > iCodePointAt || iCodePointAt > 720895) && ((786430 > iCodePointAt || iCodePointAt > 786431) && ((851966 > iCodePointAt || iCodePointAt > 851967) && ((917502 > iCodePointAt || iCodePointAt > 917503) && ((983038 > iCodePointAt || iCodePointAt > 983039) && ((1048574 > iCodePointAt || iCodePointAt > 1048575) && ((1114110 > iCodePointAt || iCodePointAt > 1114111) && ((55296 > iCodePointAt || iCodePointAt > 57343) && iCodePointAt != 65529 && iCodePointAt != 65530 && iCodePointAt != 65531 && iCodePointAt != 65532 && iCodePointAt != 65533 && ((12272 > iCodePointAt || iCodePointAt > 12283) && iCodePointAt != 832 && iCodePointAt != 833 && iCodePointAt != 8206 && iCodePointAt != 8207 && iCodePointAt != 8234 && iCodePointAt != 8235 && iCodePointAt != 8236 && iCodePointAt != 8237 && iCodePointAt != 8238 && iCodePointAt != 8298 && iCodePointAt != 8299 && iCodePointAt != 8300 && iCodePointAt != 8301 && iCodePointAt != 8302 && iCodePointAt != 8303 && iCodePointAt != 917505 && (917536 > iCodePointAt || iCodePointAt > 917631))))))))))))))))))))))))))))) {
                                directionality = Character.getDirectionality(iCodePointAt);
                                boolean z6 = directionality != 1 || directionality == 2;
                                z |= z6;
                                if (directionality == 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z2 |= z4;
                                if (iCharCount == 0 || !z6) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                z3 |= z5;
                                iCharCount += Character.charCount(iCodePointAt);
                                if (!z3 && iCharCount >= strNormalize.length() && !z6) {
                                    lw.n("First character is RandALCat, but last character is not");
                                    return;
                                }
                                bArr3 = bArr17;
                            }
                        }
                        lw.n(ps4.g(iCodePointAt, iCharCount, "Prohibited character ", " at position "));
                        return;
                    }
                    bArr9 = bArr3;
                    if (z && z2) {
                        lw.n("Contains both RandALCat characters and LCat characters");
                        return;
                    }
                } else {
                    bArr9 = bArr3;
                }
                str = strNormalize;
                bytes = str.getBytes(charset);
                if (iR1 != 6 || iR1 == 5) {
                    bArr10 = bArr4;
                    bArr11 = bArr9;
                    if (bytes.length <= 127) {
                        i4 = 0;
                    } else {
                        byte[] bArr18 = new byte[127];
                        i4 = 0;
                        System.arraycopy(bytes, 0, bArr18, 0, 127);
                        bytes = bArr18;
                    }
                    bArr12 = new byte[32];
                    bArr13 = new byte[i];
                    if (bArr10.length < 40) {
                        lw.u("Owner password is too short");
                        return;
                    }
                    System.arraycopy(bArr10, i4, bArr12, i4, 32);
                    i5 = 8;
                    System.arraycopy(bArr10, 32, bArr13, i4, 8);
                    if (iR1 == 5) {
                        bArrJ = k(bytes, bArr13, bArr11);
                    } else {
                        bArrJ = j(bytes, bArr13, bArr11);
                    }
                    zEquals = Arrays.equals(bArrJ, bArr12);
                } else {
                    bArr10 = bArr4;
                    byte[] bArrL = l(bytes, bArr10, iR1, i2);
                    byte[] bArr19 = bArr9;
                    zEquals = m(bArrL, bArr19, bArr10, iR0, bArr2, iR1, i2, zP);
                    bArr11 = bArr19;
                    i5 = i;
                }
                if (zEquals) {
                    vv1Var = new vv1();
                    vv1Var.b = false;
                    vv1Var.a = -4;
                    vv1Var.a(11);
                    if (!vv1Var.b) {
                        vv1Var.a(5);
                    }
                    if (!vv1Var.b) {
                        vv1Var.a(10);
                    }
                    if (!vv1Var.b) {
                        vv1Var.a(9);
                    }
                    if (!vv1Var.b) {
                        vv1Var.a(i3);
                    }
                    if (!vv1Var.b) {
                        vv1Var.a(6);
                    }
                    if (!vv1Var.b) {
                        vv1Var.a(3);
                    }
                    if (!vv1Var.b) {
                        vv1Var.a(12);
                    }
                    this.g = vv1Var;
                    i7 = 5;
                    if (iR1 != 6 || iR1 == 5) {
                        bytes2 = str.getBytes(charset);
                    } else {
                        bytes2 = l(str.getBytes(charset), bArr10, iR1, i2);
                    }
                    this.b = i(bytes2, bArr10, bArr11, bArr7, bArr8, iR0, bArr2, iR1, i2, zP, true);
                    c = 1;
                    i6 = iR0;
                } else {
                    bArr14 = bArr11;
                    bArr15 = bArr10;
                    i6 = iR0;
                    if (m(str.getBytes(charset), bArr14, bArr15, i6, bArr2, iR1, i2, zP)) {
                        throw new as0("Cannot decrypt PDF, the password is incorrect");
                    }
                    vv1 vv1Var2 = new vv1();
                    vv1Var2.a = i6;
                    vv1Var2.b = true;
                    this.g = vv1Var2;
                    c = 1;
                    i7 = 5;
                    this.b = i(str.getBytes(charset), bArr15, bArr14, bArr7, bArr8, i6, bArr2, iR1, i2, zP, false);
                }
                if (iR1 != 6 || iR1 == i7) {
                    Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
                    cipher.init(2, new SecretKeySpec(this.b, "AES"));
                    li0Var5 = (li0) vh0Var.l0(ci0.V3);
                    if (li0Var5 != null) {
                        bArr16 = li0Var5.k;
                    } else {
                        bArr16 = null;
                    }
                    bArrDoFinal = cipher.doFinal(bArr16);
                    if (bArrDoFinal[9] == 97 || bArrDoFinal[10] != 100 || bArrDoFinal[11] != 98) {
                        Log.w("PdfBox-Android", "Verification of permissions failed (constant)");
                    }
                    i8 = ((bArrDoFinal[c] & 255) << 8) | (bArrDoFinal[0] & 255) | ((bArrDoFinal[2] & 255) << 16) | ((bArrDoFinal[3] & 255) << 24);
                    if (i8 != i6) {
                        Log.w("PdfBox-Android", "Verification of permissions failed (" + String.format("%08X", Integer.valueOf(i8)) + " != " + String.format("%08X", Integer.valueOf(i6)) + ")");
                    }
                    if ((zP || bArrDoFinal[i5] == 84) && (zP || bArrDoFinal[i5] == 70)) {
                        return;
                    }
                    Log.w("PdfBox-Android", "Verification of permissions failed (EncryptMetadata)");
                    return;
                }
                return;
            }
            i = 8;
            Cipher cipher2 = Cipher.getInstance("AES/ECB/NoPadding");
            cipher2.init(2, new SecretKeySpec(this.b, "AES"));
            li0Var5 = (li0) vh0Var.l0(ci0.V3);
            if (li0Var5 != null) {
                bArr16 = li0Var5.k;
            } else {
                bArr16 = null;
            }
            bArrDoFinal = cipher2.doFinal(bArr16);
            if (bArrDoFinal[9] == 97) {
                Log.w("PdfBox-Android", "Verification of permissions failed (constant)");
            } else {
                Log.w("PdfBox-Android", "Verification of permissions failed (constant)");
            }
            i8 = ((bArrDoFinal[c] & 255) << 8) | (bArrDoFinal[0] & 255) | ((bArrDoFinal[2] & 255) << 16) | ((bArrDoFinal[3] & 255) << 24);
            if (i8 != i6) {
                Log.w("PdfBox-Android", "Verification of permissions failed (" + String.format("%08X", Integer.valueOf(i8)) + " != " + String.format("%08X", Integer.valueOf(i6)) + ")");
            }
            if (zP) {
                return;
            } else {
                return;
            }
            Log.w("PdfBox-Android", "Verification of permissions failed (EncryptMetadata)");
            return;
        } catch (GeneralSecurityException e) {
            n();
            throw new IOException(e);
        }
        i2 = iL;
        if (rh0Var != null) {
            bArr = new byte[0];
        } else {
            bArr = new byte[0];
        }
        bArr2 = bArr;
        zP = v84Var.p();
        li0Var = (li0) vh0Var.l0(ci0.d5);
        if (li0Var != null) {
            bArr3 = li0Var.k;
        } else {
            bArr3 = null;
        }
        li0Var2 = (li0) vh0Var.l0(ci0.s3);
        if (li0Var2 != null) {
            bArr4 = li0Var2.k;
        } else {
            bArr4 = null;
        }
        Charset charset4 = go0.d;
        if (iR1 != 6) {
            Charset charset5 = go0.f;
            li0Var3 = (li0) vh0Var.l0(ci0.e5);
            if (li0Var3 != null) {
                bArr5 = li0Var3.k;
            } else {
                bArr5 = null;
            }
            li0Var4 = (li0) vh0Var.l0(ci0.A3);
            if (li0Var4 != null) {
                bArr6 = li0Var4.k;
            } else {
                bArr6 = null;
            }
            bArr7 = bArr6;
            bArr8 = bArr5;
            i3 = 4;
            charset = charset5;
        } else {
            Charset charset6 = go0.f;
            li0Var3 = (li0) vh0Var.l0(ci0.e5);
            if (li0Var3 != null) {
                bArr5 = li0Var3.k;
            } else {
                bArr5 = null;
            }
            li0Var4 = (li0) vh0Var.l0(ci0.A3);
            if (li0Var4 != null) {
                bArr6 = li0Var4.k;
            } else {
                bArr6 = null;
            }
            bArr7 = bArr6;
            bArr8 = bArr5;
            i3 = 4;
            charset = charset6;
        }
        if (iR1 == 6) {
            charArray = strNormalize.toCharArray();
            while (i9 < strNormalize.length()) {
                if (ds7.a(strNormalize.charAt(i9))) {
                    charArray[i9] = r8;
                }
            }
            int i12 = 0;
            while (i10 < strNormalize.length()) {
                c3 = charArray[i10];
                if (c3 == 173) {
                }
            }
            strNormalize = Normalizer.normalize(CharBuffer.wrap(charArray, 0, i12), Normalizer.Form.NFKC);
            iCharCount = 0;
            z = false;
            z2 = false;
            z3 = false;
            while (iCharCount < strNormalize.length()) {
                iCodePointAt = strNormalize.codePointAt(iCharCount);
                c2 = (char) iCodePointAt;
                if (!ds7.a(c2)) {
                    bArr17 = bArr3;
                    if (c2 >= 0) {
                        directionality = Character.getDirectionality(iCodePointAt);
                        if (directionality != 1) {
                        }
                        z |= z6;
                        if (directionality == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z2 |= z4;
                        if (iCharCount == 0) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        z3 |= z5;
                        iCharCount += Character.charCount(iCodePointAt);
                        if (!z3) {
                        }
                        bArr3 = bArr17;
                    } else {
                        directionality = Character.getDirectionality(iCodePointAt);
                        if (directionality != 1) {
                        }
                        z |= z6;
                        if (directionality == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z2 |= z4;
                        if (iCharCount == 0) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        z3 |= z5;
                        iCharCount += Character.charCount(iCodePointAt);
                        if (!z3) {
                        }
                        bArr3 = bArr17;
                    }
                }
                lw.n(ps4.g(iCodePointAt, iCharCount, "Prohibited character ", " at position "));
                return;
            }
            bArr9 = bArr3;
            if (z) {
                lw.n("Contains both RandALCat characters and LCat characters");
                return;
            }
        } else {
            bArr9 = bArr3;
        }
        str = strNormalize;
        bytes = str.getBytes(charset);
        if (iR1 != 6) {
            bArr10 = bArr4;
            bArr11 = bArr9;
            if (bytes.length <= 127) {
                i4 = 0;
            } else {
                byte[] bArr110 = new byte[127];
                i4 = 0;
                System.arraycopy(bytes, 0, bArr110, 0, 127);
                bytes = bArr110;
            }
            bArr12 = new byte[32];
            bArr13 = new byte[i];
            if (bArr10.length < 40) {
                lw.u("Owner password is too short");
                return;
            }
            System.arraycopy(bArr10, i4, bArr12, i4, 32);
            i5 = 8;
            System.arraycopy(bArr10, 32, bArr13, i4, 8);
            if (iR1 == 5) {
                bArrJ = k(bytes, bArr13, bArr11);
            } else {
                bArrJ = j(bytes, bArr13, bArr11);
            }
            zEquals = Arrays.equals(bArrJ, bArr12);
        } else {
            bArr10 = bArr4;
            bArr11 = bArr9;
            if (bytes.length <= 127) {
                i4 = 0;
            } else {
                byte[] bArr111 = new byte[127];
                i4 = 0;
                System.arraycopy(bytes, 0, bArr111, 0, 127);
                bytes = bArr111;
            }
            bArr12 = new byte[32];
            bArr13 = new byte[i];
            if (bArr10.length < 40) {
                lw.u("Owner password is too short");
                return;
            }
            System.arraycopy(bArr10, i4, bArr12, i4, 32);
            i5 = 8;
            System.arraycopy(bArr10, 32, bArr13, i4, 8);
            if (iR1 == 5) {
                bArrJ = k(bytes, bArr13, bArr11);
            } else {
                bArrJ = j(bytes, bArr13, bArr11);
            }
            zEquals = Arrays.equals(bArrJ, bArr12);
        }
        if (zEquals) {
            vv1Var = new vv1();
            vv1Var.b = false;
            vv1Var.a = -4;
            vv1Var.a(11);
            if (!vv1Var.b) {
                vv1Var.a(5);
            }
            if (!vv1Var.b) {
                vv1Var.a(10);
            }
            if (!vv1Var.b) {
                vv1Var.a(9);
            }
            if (!vv1Var.b) {
                vv1Var.a(i3);
            }
            if (!vv1Var.b) {
                vv1Var.a(6);
            }
            if (!vv1Var.b) {
                vv1Var.a(3);
            }
            if (!vv1Var.b) {
                vv1Var.a(12);
            }
            this.g = vv1Var;
            i7 = 5;
            if (iR1 != 6) {
                bytes2 = str.getBytes(charset);
            } else {
                bytes2 = str.getBytes(charset);
            }
            this.b = i(bytes2, bArr10, bArr11, bArr7, bArr8, iR0, bArr2, iR1, i2, zP, true);
            c = 1;
            i6 = iR0;
        } else {
            bArr14 = bArr11;
            bArr15 = bArr10;
            i6 = iR0;
            if (m(str.getBytes(charset), bArr14, bArr15, i6, bArr2, iR1, i2, zP)) {
                throw new as0("Cannot decrypt PDF, the password is incorrect");
            }
            vv1 vv1Var3 = new vv1();
            vv1Var3.a = i6;
            vv1Var3.b = true;
            this.g = vv1Var3;
            c = 1;
            i7 = 5;
            this.b = i(str.getBytes(charset), bArr15, bArr14, bArr7, bArr8, i6, bArr2, iR1, i2, zP, false);
        }
        if (iR1 != 6) {
        }
    }

    public final byte[] l(byte[] bArr, byte[] bArr2, int i, int i2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        MessageDigest messageDigestA = sq8.a();
        byte[] bArr3 = new byte[32];
        int iMin = Math.min(bArr.length, 32);
        System.arraycopy(bArr, 0, bArr3, 0, iMin);
        System.arraycopy(k, 0, bArr3, iMin, 32 - iMin);
        byte[] bArrDigest = messageDigestA.digest(bArr3);
        if (i == 3 || i == 4) {
            for (int i3 = 0; i3 < 50; i3++) {
                messageDigestA.update(bArrDigest, 0, i2);
                bArrDigest = messageDigestA.digest();
            }
        }
        byte[] bArr4 = new byte[i2];
        System.arraycopy(bArrDigest, 0, bArr4, 0, i2);
        if (i == 2) {
            f(bArr4, bArr2, byteArrayOutputStream);
        } else if (i == 3 || i == 4) {
            byte[] bArr5 = new byte[i2];
            byte[] byteArray = new byte[bArr2.length];
            System.arraycopy(bArr2, 0, byteArray, 0, bArr2.length);
            for (int i4 = 19; i4 >= 0; i4--) {
                System.arraycopy(bArr4, 0, bArr5, 0, i2);
                for (int i5 = 0; i5 < i2; i5++) {
                    bArr5[i5] = (byte) (bArr5[i5] ^ ((byte) i4));
                }
                byteArrayOutputStream.reset();
                f(bArr5, byteArray, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final boolean m(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, int i2, int i3, boolean z) throws IOException {
        byte[] bArr5 = bArr;
        if (i2 != 2 && i2 != 3 && i2 != 4) {
            if (i2 != 5 && i2 != 6) {
                lw.u(ps4.h(i2, "Unknown Encryption Revision "));
                return false;
            }
            if (bArr5.length > 127) {
                byte[] bArr6 = new byte[127];
                System.arraycopy(bArr5, 0, bArr6, 0, 127);
                bArr5 = bArr6;
            }
            byte[] bArr7 = new byte[32];
            byte[] bArr8 = new byte[8];
            System.arraycopy(bArr2, 0, bArr7, 0, 32);
            System.arraycopy(bArr2, 32, bArr8, 0, 8);
            return Arrays.equals(i2 == 5 ? k(bArr5, bArr8, null) : j(bArr5, bArr8, null), bArr7);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArrI = i(bArr5, bArr3, null, null, null, i, bArr4, i2, i3, z, true);
        byte[] bArr9 = k;
        if (i2 == 2) {
            f(bArrI, bArr9, byteArrayOutputStream);
        } else if (i2 == 3 || i2 == 4) {
            MessageDigest messageDigestA = sq8.a();
            messageDigestA.update(bArr9);
            messageDigestA.update(bArr4);
            byteArrayOutputStream.write(messageDigestA.digest());
            int length = bArrI.length;
            byte[] bArr10 = new byte[length];
            for (int i4 = 0; i4 < 20; i4++) {
                System.arraycopy(bArrI, 0, bArr10, 0, length);
                for (int i5 = 0; i5 < length; i5++) {
                    bArr10[i5] = (byte) (bArr10[i5] ^ i4);
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.reset();
                e(bArr10, byteArrayInputStream, byteArrayOutputStream);
            }
            byte[] bArr11 = new byte[32];
            System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr11, 0, 16);
            System.arraycopy(bArr9, 0, bArr11, 16, 16);
            byteArrayOutputStream.reset();
            byteArrayOutputStream.write(bArr11);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return i2 == 2 ? Arrays.equals(bArr2, byteArray) : Arrays.equals(Arrays.copyOf(bArr2, 16), Arrays.copyOf(byteArray, 16));
    }

    public gy5() {
    }
}
