package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yn5 {
    public static final wn5 a;
    public static final wn5 b;
    public static final eh0 c;
    public static final eh0 d;

    static {
        uc5 uc5Var = new uc5((byte) 29);
        boolean z = qj0.a;
        a = z ? new eh0(uc5Var) : new hy0(uc5Var, (byte) 0);
        xn5 xn5Var = new xn5((byte) 0);
        b = z ? new eh0(xn5Var) : new hy0(xn5Var, (byte) 0);
        tc5 tc5Var = new tc5((byte) 9);
        c = z ? new eh0(tc5Var, (byte) 23) : new eh0(tc5Var, (byte) 25);
        tc5 tc5Var2 = new tc5((byte) 10);
        d = z ? new eh0(tc5Var2, (byte) 23) : new eh0(tc5Var2, (byte) 25);
    }

    public static final zz2 a(gy2 gy2Var, boolean z) {
        if (z) {
            return b.i(gy2Var);
        }
        zz2 zz2VarI = a.i(gy2Var);
        if (zz2VarI != null) {
            return zz2VarI;
        }
        return null;
    }

    public static final Object b(gy2 gy2Var, ArrayList arrayList, boolean z) {
        return !z ? c.F(gy2Var, arrayList) : d.F(gy2Var, arrayList);
    }
}
