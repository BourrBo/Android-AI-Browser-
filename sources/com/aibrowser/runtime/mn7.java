package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mn7 {
    public static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX WARN: Code duplicated, block: B:117:0x0250  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(r40 r40Var, int i, ar6 ar6Var, int i2, pf0 pf0Var) throws mi2 {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte[][] bArr = (byte[][]) pf0Var.n;
        int i9 = pf0Var.l;
        int i10 = pf0Var.m;
        for (byte[] bArr2 : bArr) {
            Arrays.fill(bArr2, (byte) -1);
        }
        int length = a[0].length;
        d(0, 0, pf0Var);
        int i11 = i9 - length;
        d(i11, 0, pf0Var);
        d(0, i11, pf0Var);
        c(0, 7, pf0Var);
        int i12 = i9 - 8;
        c(i12, 7, pf0Var);
        c(0, i12, pf0Var);
        e(7, 0, pf0Var);
        int i13 = i10 - 8;
        e(i13, 0, pf0Var);
        int i14 = i10 - 7;
        e(7, i14, pf0Var);
        if (pf0Var.b(8, i13) == 0) {
            throw new mi2();
        }
        pf0Var.g(8, i13, 1);
        byte b2 = ar6Var.a;
        if (b2 >= 2) {
            int[] iArr = c[b2 - 1];
            int length2 = iArr.length;
            int i15 = 0;
            while (i15 < length2) {
                int i16 = iArr[i15];
                if (i16 >= 0) {
                    int length3 = iArr.length;
                    int i17 = 0;
                    while (i17 < length3) {
                        byte[][] bArr3 = bArr;
                        int i18 = iArr[i17];
                        if (i18 >= 0 && f(pf0Var.b(i18, i16))) {
                            int i19 = i18 - 2;
                            int i20 = i16 - 2;
                            int i21 = 0;
                            while (true) {
                                if (i21 >= 5) {
                                    break;
                                }
                                int[] iArr2 = b[i21];
                                int i22 = i21;
                                int i23 = 0;
                                for (int i24 = 5; i23 < i24; i24 = 5) {
                                    int i25 = i23;
                                    pf0Var.g(i19 + i23, i20 + i22, iArr2[i25]);
                                    i23 = i25 + 1;
                                    length2 = length2;
                                }
                                i21 = i22 + 1;
                            }
                        }
                        i17++;
                        bArr = bArr3;
                        i9 = i9;
                        length2 = length2;
                    }
                }
                i15++;
                bArr = bArr;
                i9 = i9;
                length2 = length2;
            }
        }
        byte[][] bArr4 = bArr;
        int i26 = i9;
        int i27 = 8;
        while (i27 < i12) {
            int i28 = i27 + 1;
            int i29 = i28 % 2;
            if (f(pf0Var.b(i27, 6))) {
                pf0Var.g(i27, 6, i29);
            }
            if (f(pf0Var.b(6, i27))) {
                pf0Var.g(6, i27, i29);
            }
            i27 = i28;
        }
        r40 r40Var2 = new r40();
        if (i2 < 0 || i2 >= 8) {
            throw new mi2("Invalid mask pattern");
        }
        if (i == 1) {
            i3 = 1;
        } else if (i == 2) {
            i3 = 0;
        } else if (i == 3) {
            i3 = 3;
        } else {
            if (i != 4) {
                throw null;
            }
            i3 = 2;
        }
        int i30 = (i3 << 3) | i2;
        r40Var2.c(i30, 5);
        r40Var2.c(b(i30, 1335), 10);
        r40 r40Var3 = new r40();
        r40Var3.c(21522, 15);
        if (r40Var2.l != r40Var3.l) {
            lw.n("Sizes don't match");
            return;
        }
        int i31 = 0;
        while (true) {
            int[] iArr3 = r40Var2.k;
            if (i31 >= iArr3.length) {
                break;
            }
            iArr3[i31] = iArr3[i31] ^ r40Var3.k[i31];
            i31++;
        }
        if (r40Var2.l != 15) {
            throw new mi2("should not happen but we got: " + r40Var2.l);
        }
        int i32 = 0;
        while (true) {
            int i33 = r40Var2.l;
            if (i32 >= i33) {
                break;
            }
            boolean zE = r40Var2.e((i33 - 1) - i32);
            int[] iArr4 = d[i32];
            int i34 = iArr4[0];
            byte[] bArr5 = bArr4[iArr4[1]];
            byte b3 = zE ? (byte) 1 : (byte) 0;
            bArr5[i34] = b3;
            if (i32 < 8) {
                i8 = (i26 - i32) - 1;
                i7 = 8;
            } else {
                i7 = (i32 - 8) + i14;
                i8 = 8;
            }
            bArr4[i7][i8] = b3;
            i32++;
        }
        if (b2 >= 7) {
            r40 r40Var4 = new r40();
            r40Var4.c(b2, 6);
            r40Var4.c(b(b2, 7973), 12);
            if (r40Var4.l != 18) {
                throw new mi2("should not happen but we got: " + r40Var4.l);
            }
            int i35 = 17;
            for (int i36 = 0; i36 < 6; i36++) {
                for (int i37 = 0; i37 < 3; i37++) {
                    boolean zE2 = r40Var4.e(i35);
                    i35--;
                    int i38 = (i10 - 11) + i37;
                    byte[] bArr6 = bArr4[i38];
                    byte b4 = zE2 ? (byte) 1 : (byte) 0;
                    bArr6[i36] = b4;
                    bArr4[i36][i38] = b4;
                }
            }
        }
        int i39 = i26 - 1;
        int i40 = i10 - 1;
        int i41 = 0;
        int i42 = -1;
        while (i39 > 0) {
            if (i39 == 6) {
                i39--;
            }
            while (i40 >= 0 && i40 < i10) {
                for (int i43 = 0; i43 < 2; i43++) {
                    int i44 = i39 - i43;
                    if (f(pf0Var.b(i44, i40))) {
                        if (i41 < r40Var.l) {
                            boolean zE3 = r40Var.e(i41);
                            i41++;
                            i4 = zE3;
                        } else {
                            i4 = 0;
                        }
                        if (i2 != -1) {
                            switch (i2) {
                                case 0:
                                    i5 = i40 + i44;
                                    i6 = i5 & 1;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case 1:
                                    i6 = i40 & 1;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case 2:
                                    i6 = i44 % 3;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case 3:
                                    i6 = (i40 + i44) % 3;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case 4:
                                    i6 = ((i44 / 3) + (i40 / 2)) & 1;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case qs4.STRING_FIELD_NUMBER /* 5 */:
                                    int i45 = i40 * i44;
                                    i6 = (i45 % 3) + (i45 & 1);
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                    int i46 = i40 * i44;
                                    i6 = ((i46 % 3) + (i46 & 1)) & 1;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                    i5 = ((i40 * i44) % 3) + ((i40 + i44) & 1);
                                    i6 = i5 & 1;
                                    if (i6 == 0) {
                                        i4 = ~i4;
                                    }
                                    break;
                                default:
                                    lw.n(ps4.h(i2, "Invalid mask pattern: "));
                                    return;
                            }
                        }
                        bArr4[i40][i44] = (byte) i4;
                    }
                }
                i40 += i42;
            }
            i42 = -i42;
            i40 += i42;
            i39 -= 2;
        }
        if (i41 == r40Var.l) {
            return;
        }
        throw new mi2("Not all bits consumed: " + i41 + '/' + r40Var.l);
    }

    public static int b(int i, int i2) {
        if (i2 == 0) {
            lw.n("0 polynomial");
            return 0;
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
        int i3 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i3) {
            iNumberOfLeadingZeros2 ^= i2 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i3);
        }
        return iNumberOfLeadingZeros2;
    }

    public static void c(int i, int i2, pf0 pf0Var) throws mi2 {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!f(pf0Var.b(i4, i2))) {
                throw new mi2();
            }
            pf0Var.g(i4, i2, 0);
        }
    }

    public static void d(int i, int i2, pf0 pf0Var) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                pf0Var.g(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void e(int i, int i2, pf0 pf0Var) throws mi2 {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!f(pf0Var.b(i, i4))) {
                throw new mi2();
            }
            pf0Var.g(i, i4, 0);
        }
    }

    public static boolean f(int i) {
        return i == -1;
    }

    public static boolean g(pj4 pj4Var) {
        return !q06.U(pj4Var.b(), ".class", true);
    }
}
