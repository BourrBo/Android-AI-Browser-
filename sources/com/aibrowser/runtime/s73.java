package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s73 {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public s73(fb4 fb4Var, float[] fArr, int[] iArr, int[] iArr2) {
        this.f = fb4Var;
        this.b = fb4Var.i();
        this.c = fArr;
        this.d = iArr;
        this.e = iArr2;
        this.a = fArr.length;
    }

    public int a(int[] iArr) {
        float[] fArrN0 = ((fb4) this.f).n().n0();
        int length = iArr.length;
        int i = 1;
        for (int i2 = length - 2; i2 >= 0; i2--) {
            i = (int) (i * fArrN0[i2]);
        }
        int i3 = 0;
        for (int i4 = length - 1; i4 >= 0; i4--) {
            i3 += iArr[i4] * i;
            int i5 = i4 - 1;
            if (i5 >= 0) {
                i = (int) (i / fArrN0[i5]);
            }
        }
        return i3;
    }

    public long b(int i, int i2) {
        int i3;
        ba1 ba1Var = (ba1) this.c;
        int[] iArr = (int[]) ba1Var.l;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) ba1Var.m;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            tl2.a("width must be >= 0");
        }
        return uz0.h(i3, i3, 0, Integer.MAX_VALUE);
    }

    public w73 c(int i) {
        oa oaVarB = ((z73) this.f).b(i);
        int i2 = oaVarB.l;
        int size = ((List) oaVarB.m).size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.a) ? 0 : this.b;
        v73[] v73VarArr = new v73[size];
        int i5 = 0;
        while (true) {
            List list = (List) oaVarB.m;
            if (i3 >= size) {
                return new w73(i, v73VarArr, (ba1) this.d, list, i4);
            }
            int i6 = (int) ((bd2) list.get(i3)).a;
            v73 v73VarW = ((r73) this.e).w(i2 + i3, i5, i6, i4, b(i5, i6));
            i5 += i6;
            v73VarArr[i3] = v73VarW;
            i3++;
        }
    }

    public int[][] d() {
        fb4 fb4Var = (fb4) this.f;
        if (fb4Var.t == null) {
            int size = fb4Var.o;
            if (size == -1) {
                rh0 rh0Var = fb4Var.m;
                if (rh0Var == null) {
                    rh0Var = (rh0) fb4Var.G().l0(ci0.n1);
                    fb4Var.m = rh0Var;
                }
                size = rh0Var.k.size() / 2;
                fb4Var.o = size;
            }
            int i = fb4Var.i();
            rh0 rh0VarN = fb4Var.n();
            int iH0 = 1;
            for (int i2 = 0; i2 < size; i2++) {
                iH0 *= rh0VarN.h0(i2, -1);
            }
            fb4Var.t = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iH0, i);
            int iR0 = fb4Var.G().r0(ci0.Y, null, -1);
            try {
                ai0 ai0VarG = fb4Var.k.g();
                zm3 zm3Var = new zm3(ai0VarG);
                int i3 = 0;
                for (int i4 = 0; i4 < iH0; i4++) {
                    for (int i5 = 0; i5 < i; i5++) {
                        fb4Var.t[i3][i5] = (int) zm3Var.c(iR0);
                    }
                    i3++;
                }
                zm3Var.close();
                ai0VarG.close();
            } catch (IOException e) {
                Log.e("PdfBox-Android", "IOException while reading the sample values of this function.", e);
            }
        }
        return fb4Var.t;
    }

    public float[] e(int[] iArr, int i) {
        int[] iArr2 = (int[]) this.e;
        int i2 = this.b;
        float[] fArr = new float[i2];
        float[] fArr2 = (float[]) this.c;
        int length = fArr2.length - 1;
        int[] iArr3 = (int[]) this.d;
        int i3 = 0;
        if (i == length) {
            int i4 = iArr3[i];
            if (i4 == iArr2[i]) {
                iArr[i] = i4;
                int[] iArr4 = d()[a(iArr)];
                while (i3 < i2) {
                    fArr[i3] = iArr4[i3];
                    i3++;
                }
            } else {
                iArr[i] = i4;
                int[] iArr5 = d()[a(iArr)];
                iArr[i] = iArr2[i];
                int[] iArr6 = d()[a(iArr)];
                while (i3 < i2) {
                    fArr[i3] = eb4.l(fArr2[i], iArr3[i], iArr2[i], iArr5[i3], iArr6[i3]);
                    i3++;
                }
            }
        } else {
            int i5 = iArr3[i];
            if (i5 == iArr2[i]) {
                iArr[i] = i5;
                return e(iArr, i + 1);
            }
            iArr[i] = i5;
            int i6 = i + 1;
            float[] fArrE = e(iArr, i6);
            iArr[i] = iArr2[i];
            float[] fArrE2 = e(iArr, i6);
            while (i3 < i2) {
                fArr[i3] = eb4.l(fArr2[i], iArr3[i], iArr2[i], fArrE[i3], fArrE2[i3]);
                i3++;
            }
        }
        return fArr;
    }

    public s73(ba1 ba1Var, int i, int i2, r73 r73Var, z73 z73Var) {
        this.d = ba1Var;
        this.c = ba1Var;
        this.a = i;
        this.b = i2;
        this.e = r73Var;
        this.f = z73Var;
    }
}
