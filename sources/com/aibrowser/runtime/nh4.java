package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nh4 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        rc6[] rc6VarArr = qc6.b;
        a = qc6.c;
    }

    public static final mh4 a(mh4 mh4Var, int i, int i2, long j, gb6 gb6Var, xn4 xn4Var, le3 le3Var, int i3, int i4, vb6 vb6Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        gb6 gb6Var2 = gb6Var;
        xn4 xn4Var2 = xn4Var;
        le3 le3Var2 = le3Var;
        int i7 = i3;
        int i8 = i4;
        vb6 vb6Var2 = vb6Var;
        if (i5 == 0 || i5 == mh4Var.a) {
            rc6[] rc6VarArr = qc6.b;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (qc6.a(j3, mh4Var.c)) {
                }
            }
            if ((gb6Var2 == null || gb6Var2.equals(mh4Var.d)) && ((i6 == 0 || i6 == mh4Var.b) && ((xn4Var2 == null || xn4Var2.equals(mh4Var.e)) && ((le3Var2 == null || le3Var2.equals(mh4Var.f)) && ((i7 == 0 || i7 == mh4Var.g) && ((i8 == 0 || i8 == mh4Var.h) && (vb6Var2 == null || vb6Var2.equals(mh4Var.i)))))))) {
                return mh4Var;
            }
        } else {
            j2 = 0;
        }
        rc6[] rc6VarArr2 = qc6.b;
        if ((j3 & 1095216660480L) == j2) {
            j3 = mh4Var.c;
        }
        if (gb6Var2 == null) {
            gb6Var2 = mh4Var.d;
        }
        if (i5 == 0) {
            i5 = mh4Var.a;
        }
        if (i6 == 0) {
            i6 = mh4Var.b;
        }
        xn4 xn4Var3 = mh4Var.e;
        if (xn4Var3 != null && xn4Var2 == null) {
            xn4Var2 = xn4Var3;
        }
        if (le3Var2 == null) {
            le3Var2 = mh4Var.f;
        }
        if (i7 == 0) {
            i7 = mh4Var.g;
        }
        if (i8 == 0) {
            i8 = mh4Var.h;
        }
        if (vb6Var2 == null) {
            vb6Var2 = mh4Var.i;
        }
        return new mh4(i5, i6, j3, gb6Var2, xn4Var2, le3Var2, i7, i8, vb6Var2);
    }
}
