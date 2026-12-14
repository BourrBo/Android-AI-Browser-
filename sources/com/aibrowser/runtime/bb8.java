package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bb8 {
    public static final void a(fr2 fr2Var, ap4 ap4Var) {
        pt ptVar = (pt) fr2Var.l;
        uq6 uq6Var = (uq6) ptVar.c;
        i51[] i51VarArr = uq6Var.d;
        uq6 uq6Var2 = (uq6) ptVar.b;
        i51[] i51VarArr2 = uq6Var2.d;
        boolean zL = qu2.l(ap4Var);
        long j = ap4Var.b;
        if (zL) {
            ix.E0(0, i51VarArr2.length, null, i51VarArr2);
            uq6Var2.e = 0;
            ix.E0(0, i51VarArr.length, null, i51VarArr);
            uq6Var.e = 0;
            ptVar.a = 0L;
        }
        if (!qu2.n(ap4Var)) {
            List listB = ap4Var.b();
            int i = 0;
            for (int size = listB.size(); i < size; size = size) {
                ve2 ve2Var = (ve2) listB.get(i);
                ptVar.a(ve2Var.a, c34.f(ve2Var.e, 0L));
                i++;
            }
            ptVar.a(j, c34.f(ap4Var.n, 0L));
        }
        if (qu2.n(ap4Var) && j - ptVar.a > 40) {
            ix.E0(0, i51VarArr2.length, null, i51VarArr2);
            uq6Var2.e = 0;
            ix.E0(0, i51VarArr.length, null, i51VarArr);
            uq6Var.e = 0;
            ptVar.a = 0L;
        }
        ptVar.a = j;
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0031  */
    /* JADX WARN: Code duplicated, block: B:26:0x003b  */
    public static boolean c(t55 t55Var, t45 t45Var) {
        String strA;
        t45Var.getClass();
        int i = t55Var.n;
        if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
            if (i == 307) {
                strA = t55Var.p.a("Expires");
                if (strA == null) {
                    strA = null;
                }
                if (strA == null && t55Var.a().c == -1 && !t55Var.a().f && !t55Var.a().e) {
                    return false;
                }
            } else if (i != 308 && i != 404 && i != 405) {
                switch (i) {
                    case 300:
                    case 301:
                        break;
                    case 302:
                        strA = t55Var.p.a("Expires");
                        if (strA == null) {
                            strA = null;
                        }
                        if (strA == null) {
                            return false;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        if (t55Var.a().b) {
            return false;
        }
        si0 si0VarB = t45Var.f;
        if (si0VarB == null) {
            int i2 = si0.n;
            si0VarB = va8.b(t45Var.c);
            t45Var.f = si0VarB;
        }
        return !si0VarB.b;
    }

    public static final void d(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            rl2.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float fB = b(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : b(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fB2 = b(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fB2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fB2 / fArr11[i14];
        }
    }
}
