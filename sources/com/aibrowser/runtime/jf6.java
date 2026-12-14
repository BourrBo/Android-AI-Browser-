package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jf6 {
    public static final long a = n88.b(0, 0, 0, 0);
    public static final /* synthetic */ int b = 0;

    public static final int a(long j, p53 p53Var) {
        if ((Long.MIN_VALUE & j) != 0 && p53Var != p53.k) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static final int b(long j, p53 p53Var) {
        if ((Long.MIN_VALUE & j) == 0 || p53Var == p53.k) {
            j >>= 30;
        }
        return ((int) j) & 32767;
    }

    public static final int c(long j) {
        return ((int) (j >> 45)) & 32767;
    }

    public static final int d(long j) {
        return ((int) (j >> 15)) & 32767;
    }
}
