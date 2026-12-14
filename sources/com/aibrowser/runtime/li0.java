package com.aibrowser.runtime;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class li0 extends th0 {
    public static final boolean l = Boolean.getBoolean("com.tom_roush.pdfbox.forceParsing");
    public byte[] k;

    public li0(String str) {
        for (char c : str.toCharArray()) {
            if (!ka4.b.containsKey(Character.valueOf(c))) {
                byte[] bytes = str.getBytes(go0.b);
                byte[] bArr = new byte[bytes.length + 2];
                this.k = bArr;
                bArr[0] = -2;
                bArr[1] = -1;
                System.arraycopy(bytes, 0, bArr, 2, bytes.length);
                return;
            }
        }
        int[] iArr = ka4.a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (char c2 : str.toCharArray()) {
            Integer num = (Integer) ka4.b.get(Character.valueOf(c2));
            if (num == null) {
                byteArrayOutputStream.write(0);
            } else {
                byteArrayOutputStream.write(num.intValue());
            }
        }
        this.k = byteArrayOutputStream.toByteArray();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof li0) {
            return f0().equals(((li0) obj).f0());
        }
        return false;
    }

    public final String f0() {
        byte[] bArr = this.k;
        if (bArr.length >= 2) {
            byte b = bArr[0];
            if ((b & 255) == 254 && (bArr[1] & 255) == 255) {
                return new String(bArr, 2, bArr.length - 2, go0.b);
            }
            if ((b & 255) == 255 && (bArr[1] & 255) == 254) {
                return new String(bArr, 2, bArr.length - 2, go0.c);
            }
        }
        int[] iArr = ka4.a;
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            int i = b2 & 255;
            int[] iArr2 = ka4.a;
            if (i >= 256) {
                sb.append('?');
            } else {
                sb.append((char) iArr2[i]);
            }
        }
        return sb.toString();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.k);
    }

    public final String toString() {
        return "COSString{" + f0() + "}";
    }

    public li0(byte[] bArr) {
        this.k = (byte[]) bArr.clone();
    }
}
