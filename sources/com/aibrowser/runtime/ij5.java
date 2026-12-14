package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ij5 {
    public static final byte[] j = {115, 65, 108, 84};
    public byte[] b;
    public boolean d;
    public boolean f;
    public ci0 h;
    public ci0 i;
    public short a = 40;
    public final pf0 c = new pf0((byte) 4);
    public final Set e = Collections.newSetFromMap(new IdentityHashMap());
    public vv1 g = null;

    public static boolean g(byte[] bArr, ByteArrayInputStream byteArrayInputStream, OutputStream outputStream) throws IOException {
        int iD = (int) wk8.d(byteArrayInputStream, bArr);
        if (iD == 0) {
            return false;
        }
        if (iD == bArr.length) {
            return true;
        }
        StringBuilder sbP = ps4.p("AES initialization vector not fully read: only ", iD, " bytes read instead of ");
        sbP.append(bArr.length);
        throw new IOException(sbP.toString());
    }

    public final void a(th0 th0Var, long j2, long j3) throws IOException {
        boolean z = th0Var instanceof li0;
        Set set = this.e;
        if (!z) {
            if (th0Var instanceof ki0) {
                if (set.contains(th0Var)) {
                    return;
                }
                set.add(th0Var);
                c((ki0) th0Var, j2, j3);
                return;
            }
            if (th0Var instanceof vh0) {
                b((vh0) th0Var, j2, j3);
                return;
            }
            if (th0Var instanceof rh0) {
                rh0 rh0Var = (rh0) th0Var;
                for (int i = 0; i < rh0Var.k.size(); i++) {
                    a(rh0Var.g0(i), j2, j3);
                }
                return;
            }
            return;
        }
        if (set.contains(th0Var)) {
            return;
        }
        set.add(th0Var);
        li0 li0Var = (li0) th0Var;
        if (ci0.o2.equals(this.i)) {
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(li0Var.k);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d(j2, j3, byteArrayInputStream, byteArrayOutputStream);
            li0Var.k = (byte[]) byteArrayOutputStream.toByteArray().clone();
        } catch (IOException e) {
            Log.e("PdfBox-Android", "Failed to decrypt COSString of length " + li0Var.k.length + " in object " + j2 + ": " + e.getMessage());
        }
    }

    public final void b(vh0 vh0Var, long j2, long j3) {
        ij5 ij5Var;
        long j4;
        long j5;
        if (vh0Var.s0(ci0.s0) != null) {
            return;
        }
        th0 th0VarL0 = vh0Var.l0(ci0.Z4);
        boolean z = ci0.A4.equals(th0VarL0) || ci0.m1.equals(th0VarL0) || ((vh0Var.l0(ci0.K0) instanceof li0) && (vh0Var.l0(ci0.f0) instanceof rh0));
        for (Map.Entry entry : vh0Var.k.entrySet()) {
            if (!z || !ci0.K0.equals(entry.getKey())) {
                th0 th0Var = (th0) entry.getValue();
                if ((th0Var instanceof li0) || (th0Var instanceof rh0) || (th0Var instanceof vh0)) {
                    ij5Var = this;
                    j4 = j2;
                    j5 = j3;
                    ij5Var.a(th0Var, j4, j5);
                } else {
                    ij5Var = this;
                    j4 = j2;
                    j5 = j3;
                }
                this = ij5Var;
                j2 = j4;
                j3 = j5;
            }
        }
    }

    public final void c(ki0 ki0Var, long j2, long j3) throws IOException {
        if (ci0.o2.equals(this.h)) {
            return;
        }
        ci0 ci0VarJ0 = ki0Var.j0(ci0.Z4);
        if ((this.d || !ci0.g3.equals(ci0VarJ0)) && !ci0.s5.equals(ci0VarJ0)) {
            if (ci0.g3.equals(ci0VarJ0)) {
                ry4 ry4VarH0 = ki0Var.H0();
                byte[] bArr = new byte[10];
                wk8.d(ry4VarH0, bArr);
                ry4VarH0.close();
                if (Arrays.equals(bArr, "<?xpacket ".getBytes(go0.d))) {
                    Log.w("PdfBox-Android", "Metadata is not encrypted, but was expected to be");
                    Log.w("PdfBox-Android", "Read PDF specification about EncryptMetadata (default value: true)");
                    return;
                }
            }
            b(ki0Var, j2, j3);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(wk8.e(ki0Var.H0()));
            ji0 ji0VarI0 = ki0Var.I0();
            try {
                try {
                    d(j2, j3, byteArrayInputStream, ji0VarI0);
                    ji0VarI0.close();
                } catch (IOException e) {
                    Log.e("PdfBox-Android", e.getClass().getSimpleName() + " thrown when decrypting object " + j2 + " " + j3 + " obj");
                    throw e;
                }
            } catch (Throwable th) {
                ji0VarI0.close();
                throw th;
            }
        }
    }

    public final void d(long j2, long j3, ByteArrayInputStream byteArrayInputStream, OutputStream outputStream) throws IOException {
        if (this.f && this.b.length == 32) {
            byte[] bArr = new byte[16];
            if (g(bArr, byteArrayInputStream, outputStream)) {
                try {
                    byte[] bArr2 = this.b;
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(bArr));
                    CipherInputStream cipherInputStream = new CipherInputStream(byteArrayInputStream, cipher);
                    try {
                        try {
                            wk8.c(cipherInputStream, outputStream);
                        } catch (Throwable th) {
                            cipherInputStream.close();
                            throw th;
                        }
                    } catch (IOException e) {
                        if (!(e.getCause() instanceof GeneralSecurityException)) {
                            throw e;
                        }
                        Log.d("PdfBox-Android", "A GeneralSecurityException occurred when decrypting some stream data", e);
                    }
                    cipherInputStream.close();
                } catch (GeneralSecurityException e2) {
                    throw new IOException(e2);
                }
            }
        } else {
            byte[] bArr3 = this.b;
            int length = bArr3.length;
            int i = length + 5;
            byte[] bArr4 = new byte[i];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            bArr4[length] = (byte) (j2 & 255);
            bArr4[length + 1] = (byte) ((j2 >> 8) & 255);
            bArr4[length + 2] = (byte) ((j2 >> 16) & 255);
            bArr4[length + 3] = (byte) (j3 & 255);
            bArr4[length + 4] = (byte) ((j3 >> 8) & 255);
            MessageDigest messageDigestA = sq8.a();
            messageDigestA.update(bArr4);
            if (this.f) {
                messageDigestA.update(j);
            }
            byte[] bArrDigest = messageDigestA.digest();
            int iMin = Math.min(i, 16);
            byte[] bArr5 = new byte[iMin];
            System.arraycopy(bArrDigest, 0, bArr5, 0, iMin);
            if (this.f) {
                byte[] bArr6 = new byte[16];
                if (g(bArr6, byteArrayInputStream, outputStream)) {
                    try {
                        Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        cipher2.init(2, new SecretKeySpec(bArr5, "AES"), new IvParameterSpec(bArr6));
                        byte[] bArr7 = new byte[256];
                        while (true) {
                            int i2 = byteArrayInputStream.read(bArr7);
                            if (i2 == -1) {
                                break;
                            }
                            byte[] bArrUpdate = cipher2.update(bArr7, 0, i2);
                            if (bArrUpdate != null) {
                                outputStream.write(bArrUpdate);
                            }
                        }
                        outputStream.write(cipher2.doFinal());
                    } catch (GeneralSecurityException e3) {
                        throw new IOException(e3);
                    }
                }
            } else {
                e(bArr5, byteArrayInputStream, outputStream);
            }
        }
        outputStream.flush();
    }

    public final void e(byte[] bArr, ByteArrayInputStream byteArrayInputStream, OutputStream outputStream) throws IOException {
        pf0 pf0Var = this.c;
        pf0Var.k(bArr);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i = byteArrayInputStream.read(bArr2);
            if (i == -1) {
                return;
            }
            for (int i2 = 0; i2 < i; i2++) {
                pf0Var.t(bArr2[i2], outputStream);
            }
        }
    }

    public final void f(byte[] bArr, byte[] bArr2, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        pf0 pf0Var = this.c;
        pf0Var.k(bArr);
        for (byte b : bArr2) {
            pf0Var.t(b, byteArrayOutputStream);
        }
    }

    public abstract void h(v84 v84Var, rh0 rh0Var, cf8 cf8Var);
}
