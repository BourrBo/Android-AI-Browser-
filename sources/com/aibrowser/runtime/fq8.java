package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fq8 {
    public static final long a(long j) {
        if (j < 0) {
            zs8 zs8Var = un1.l;
            return un1.n;
        }
        zs8 zs8Var2 = un1.l;
        return un1.m;
    }

    public static final long b(long j, long j2) {
        long j3 = j - j2;
        long j4 = (j3 ^ j) & (~(j3 ^ j2));
        yn1 yn1Var = yn1.NANOSECONDS;
        if (j4 >= 0) {
            return mg8.e(j3, yn1Var);
        }
        yn1 yn1Var2 = yn1.MILLISECONDS;
        if (yn1Var.compareTo(yn1Var2) >= 0) {
            return un1.j(a(j3));
        }
        long j5 = (j / 1000000) - (j2 / 1000000);
        long j6 = (j % 1000000) - (j2 % 1000000);
        zs8 zs8Var = un1.l;
        return un1.h(mg8.e(j5, yn1Var2), mg8.e(j6, yn1Var));
    }
}
