package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class im7 {
    public static final vs0 a = vs0.u;
    public static final float b = 1.0f;

    public static String a(xf0 xf0Var, xf0[] xf0VarArr, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int iD = xf0Var.d();
        int i5 = 0;
        while (i5 < iD) {
            int i6 = (i5 + iD) / 2;
            while (i6 > -1 && xf0Var.i(i6) != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (xf0Var.i(i2) == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte bI = xf0VarArr[i10].i(i11);
                    byte[] bArr = kz6.a;
                    int i13 = bI & 255;
                    z = z2;
                    i3 = i13;
                }
                byte bI2 = xf0Var.i(i7 + i12);
                byte[] bArr2 = kz6.a;
                i4 = i3 - (bI2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (xf0VarArr[i10].d() != i11) {
                    z2 = z;
                } else {
                    if (i10 == xf0VarArr.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int iD2 = xf0VarArr[i10].d() - i11;
                    int length = xf0VarArr.length;
                    for (int i15 = i10 + 1; i15 < length; i15++) {
                        iD2 += xf0VarArr[i15].d();
                    }
                    if (iD2 >= i14) {
                        if (iD2 <= i14) {
                            return xf0Var.o(i7, i9 + i7).n(ho0.a);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            iD = i6;
        }
        return null;
    }
}
