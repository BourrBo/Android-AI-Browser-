package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g86 {
    public static final String a = q06.Y(10, hy5.n);

    public static long a(jc6 jc6Var, wc1 wc1Var, g42 g42Var) throws IOException {
        bh bhVarB = b(jc6Var, wc1Var, g42Var, 1, false);
        return (((long) fo2.i(bhVarB.a.b())) << 32) | (((long) fo2.i(bhVarB.f)) & 4294967295L);
    }

    public static final bh b(jc6 jc6Var, wc1 wc1Var, g42 g42Var, int i, boolean z) throws IOException {
        String strL0 = is0.L0(et2.R(0, i), "\n", null, null, new xn5((byte) 16), 30);
        lq1 lq1Var = lq1.k;
        return tk7.a(new fh(strL0, jc6Var, lq1Var, lq1Var, g42Var, wc1Var, z), uz0.b(0, 0, 0, 0, 15), i, 1);
    }
}
