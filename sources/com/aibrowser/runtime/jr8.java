package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jr8 {
    public static final zh1 a(zh1 zh1Var, zh1 zh1Var2, nl5 nl5Var, long j, pk5 pk5Var) {
        if (pk5Var == null) {
            return au7.d(zh1Var, zh1Var2);
        }
        int iCompare = nl5Var.g.compare(Long.valueOf(pk5Var.c), Long.valueOf(j));
        if (iCompare < 0) {
            return zh1.k;
        }
        return iCompare > 0 ? zh1.m : zh1.l;
    }

    public static final int b(long j, pb6 pb6Var) {
        int i = (int) (4294967295L & j);
        if (Float.intBitsToFloat(i) <= 0.0f) {
            return 0;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        hs3 hs3Var = pb6Var.b;
        return fIntBitsToFloat >= hs3Var.e ? pb6Var.a.a.l.length() : hs3Var.g(j);
    }
}
