package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tm4 implements wc1 {
    public boolean k;

    public static void f(tm4 tm4Var, um4 um4Var, int i, int i2) {
        tm4Var.e(um4Var);
        um4Var.h0(vn2.c((((long) i2) & 4294967295L) | (((long) i) << 32), um4Var.o), 0.0f, null);
    }

    public static void g(tm4 tm4Var, um4 um4Var, long j) {
        tm4Var.e(um4Var);
        um4Var.h0(vn2.c(j, um4Var.o), 0.0f, null);
    }

    public static void i(tm4 tm4Var, um4 um4Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (tm4Var.c() == p53.k || tm4Var.d() == 0) {
            tm4Var.e(um4Var);
            um4Var.h0(vn2.c(j, um4Var.o), 0.0f, null);
        } else {
            int iD = (tm4Var.d() - um4Var.k) - ((int) (j >> 32));
            tm4Var.e(um4Var);
            um4Var.h0(vn2.c((((long) iD) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), um4Var.o), 0.0f, null);
        }
    }

    public static void k(tm4 tm4Var, um4 um4Var, int i, int i2) {
        tc3 tc3Var = vm4.a;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (tm4Var.c() == p53.k || tm4Var.d() == 0) {
            tm4Var.e(um4Var);
            um4Var.h0(vn2.c(j, um4Var.o), 0.0f, tc3Var);
        } else {
            int iD = (tm4Var.d() - um4Var.k) - ((int) (j >> 32));
            tm4Var.e(um4Var);
            um4Var.h0(vn2.c((((long) iD) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), um4Var.o), 0.0f, tc3Var);
        }
    }

    public static void l(tm4 tm4Var, um4 um4Var, k82 k82Var) {
        tm4Var.e(um4Var);
        um4Var.h0(vn2.c(0L, um4Var.o), 0.0f, k82Var);
    }

    public static void p(tm4 tm4Var, um4 um4Var, long j) {
        tc3 tc3Var = vm4.a;
        tm4Var.e(um4Var);
        um4Var.h0(vn2.c(j, um4Var.o), 0.0f, tc3Var);
    }

    public float b(kg2 kg2Var) {
        return Float.NaN;
    }

    public abstract p53 c();

    public abstract int d();

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(um4 um4Var) {
        if (um4Var instanceof or3) {
            ((or3) um4Var).L(this.k);
        }
    }
}
