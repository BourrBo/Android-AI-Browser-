package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y1 {
    public z1[] k;
    public int l;
    public int m;
    public p16 n;

    public final z1 a() {
        z1 z1VarB;
        p16 p16Var;
        synchronized (this) {
            try {
                z1[] z1VarArrC = this.k;
                if (z1VarArrC == null) {
                    z1VarArrC = c();
                    this.k = z1VarArrC;
                } else if (this.l >= z1VarArrC.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(z1VarArrC, z1VarArrC.length * 2);
                    this.k = (z1[]) objArrCopyOf;
                    z1VarArrC = (z1[]) objArrCopyOf;
                }
                int i = this.m;
                do {
                    z1VarB = z1VarArrC[i];
                    if (z1VarB == null) {
                        z1VarB = b();
                        z1VarArrC[i] = z1VarB;
                    }
                    i++;
                    if (i >= z1VarArrC.length) {
                        i = 0;
                    }
                } while (!z1VarB.a(this));
                this.m = i;
                this.l++;
                p16Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (p16Var != null) {
            p16Var.u(1);
        }
        return z1VarB;
    }

    public z1 b() {
        mq5 mq5Var = new mq5();
        mq5Var.a = -1L;
        return mq5Var;
    }

    public z1[] c() {
        return new mq5[2];
    }

    public final void f(z1 z1Var) {
        p16 p16Var;
        int i;
        g11[] g11VarArrB;
        synchronized (this) {
            try {
                int i2 = this.l - 1;
                this.l = i2;
                p16Var = this.n;
                if (i2 == 0) {
                    this.m = 0;
                }
                z1Var.getClass();
                g11VarArrB = z1Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (g11 g11Var : g11VarArrB) {
            if (g11Var != null) {
                g11Var.resumeWith(nm6.a);
            }
        }
        if (p16Var != null) {
            p16Var.u(-1);
        }
    }

    public final p16 g() {
        p16 p16Var;
        synchronized (this) {
            p16Var = this.n;
            if (p16Var == null) {
                int i = this.l;
                p16Var = new p16(1, Integer.MAX_VALUE, kd0.l);
                p16Var.B(Integer.valueOf(i));
                this.n = p16Var;
            }
        }
        return p16Var;
    }
}
