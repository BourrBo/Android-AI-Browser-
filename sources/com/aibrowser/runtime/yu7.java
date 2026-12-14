package com.aibrowser.runtime;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yu7 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(String str, int i, int i2, String str2, int i3) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        int i5 = i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        return b(str, i4, i5, str2, z, z2, z3, z4, 128);
    }

    public static String b(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) throws EOFException {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 64) == 0 ? z4 : false;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z7) || j06.g0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z5 || (z6 && !c(iCharCount, str, length)))) || (iCodePointAt == 43 && z3)))) {
                id0 id0Var = new id0();
                id0Var.p0(i4, str, iCharCount);
                id0 id0Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z5 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 32 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            id0Var.q0("+");
                        } else if (iCodePointAt2 == 43 && z3) {
                            id0Var.q0(z5 ? "+" : "%2B");
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z7) || j06.g0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z5 || (z6 && !c(iCharCount, str, length)))))) {
                            if (id0Var2 == null) {
                                id0Var2 = new id0();
                            }
                            id0Var2.r0(iCodePointAt2);
                            while (!id0Var2.w()) {
                                byte bH = id0Var2.H();
                                id0Var.l0(37);
                                char[] cArr = a;
                                id0Var.l0(cArr[((bH & 255) >> 4) & 15]);
                                id0Var.l0(cArr[bH & 15]);
                            }
                        } else {
                            id0Var.r0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                }
                return id0Var.O();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static final boolean c(int i, String str, int i2) {
        str.getClass();
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && kz6.n(str.charAt(i + 1)) != -1 && kz6.n(str.charAt(i3)) != -1;
    }

    public static String d(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                id0 id0Var = new id0();
                id0Var.p0(i, str, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iN = kz6.n(str.charAt(iCharCount + 1));
                        int iN2 = kz6.n(str.charAt(i4));
                        if (iN == -1 || iN2 == -1) {
                            id0Var.r0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            id0Var.l0((iN << 4) + iN2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        id0Var.l0(32);
                        iCharCount++;
                    } else {
                        id0Var.r0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return id0Var.O();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static final e12 e(o82 o82Var) {
        return y75.p(new d45(new r12((byte) 23, null, o82Var), (byte) 26), -2);
    }
}
