package com.aibrowser.runtime;

import java.net.URI;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class aa8 {
    /* JADX WARN: Code duplicated, block: B:11:0x003c  */
    public static boolean a(String str) {
        Object a65Var;
        boolean z;
        str.getClass();
        try {
            URI uri = new URI(str);
            Set setF1 = ix.f1(new String[]{"http", "https"});
            String scheme = uri.getScheme();
            scheme.getClass();
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (setF1.contains(lowerCase)) {
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                z = true;
                if (!q06.U(path, ".pdf", true)) {
                    z = false;
                }
            } else {
                z = false;
            }
            a65Var = Boolean.valueOf(z);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Object obj = Boolean.FALSE;
        if (a65Var instanceof a65) {
            a65Var = obj;
        }
        return ((Boolean) a65Var).booleanValue();
    }

    public static final kl6 b(String str) {
        int i;
        rl3.u(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i3 = i2 * 10;
            int i4 = iDigit + i3;
            if (Integer.compareUnsigned(i4, i3) < 0) {
                return null;
            }
            i++;
            i2 = i4;
        }
        return new kl6(i2);
    }

    public static final pl6 c(String str) {
        str.getClass();
        rl3.u(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, 10L);
                if (Long.compareUnsigned(j, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j2 = j * 10;
            long j3 = (((long) iDigit) & 4294967295L) + j2;
            if (Long.compareUnsigned(j3, j2) < 0) {
                return null;
            }
            i++;
            j = j3;
        }
        return new pl6(j);
    }
}
