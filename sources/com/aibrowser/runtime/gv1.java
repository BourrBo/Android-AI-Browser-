package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gv1 implements Runnable, Comparable, gj1 {
    private volatile Object _heap;
    public long k;
    public int l = -1;

    public gv1(long j) {
        this.k = j;
    }

    @Override // com.aibrowser.runtime.gj1
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                nv5 nv5Var = ds3.j;
                if (obj == nv5Var) {
                    return;
                }
                hv1 hv1Var = obj instanceof hv1 ? (hv1) obj : null;
                if (hv1Var != null) {
                    synchronized (hv1Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof cd6 ? (cd6) obj2 : null) != null) {
                            hv1Var.c(this.l);
                        }
                    }
                }
                this._heap = nv5Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, hv1 hv1Var, iv1 iv1Var) {
        synchronized (this) {
            if (this._heap == ds3.j) {
                return 2;
            }
            synchronized (hv1Var) {
                try {
                    gv1[] gv1VarArr = hv1Var.a;
                    gv1 gv1Var = gv1VarArr != null ? gv1VarArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = iv1.q;
                    if (mx.a.getIntVolatile(iv1Var, iv1.s) == 1) {
                        return 1;
                    }
                    if (gv1Var == null) {
                        hv1Var.c = j;
                    } else {
                        long j2 = gv1Var.k;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        long j3 = hv1Var.c;
                        if (j - j3 > 0) {
                            hv1Var.c = j;
                        } else {
                            j = j3;
                        }
                    }
                    if (this.k - j < 0) {
                        this.k = j;
                    }
                    hv1Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.k - ((gv1) obj).k;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(hv1 hv1Var) {
        if (this._heap != ds3.j) {
            this._heap = hv1Var;
        } else {
            lw.n("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.k + ']';
    }
}
