package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hz6 {
    public static lq3 a(lq3 lq3Var) {
        return lq3Var.y0(new nx());
    }

    public static final boolean b(long j, int i, int i2) {
        int iJ = tz0.j(j);
        if (i > tz0.h(j) || iJ > i) {
            return false;
        }
        return i2 <= tz0.g(j) && tz0.i(j) <= i2;
    }

    public static final lg4 c(lg4 lg4Var, o82 o82Var) {
        lg4Var.getClass();
        return new lg4(new d14((byte) 7, lg4Var.a, o82Var, false), lg4Var.b, lg4Var.c, ke0.u);
    }
}
