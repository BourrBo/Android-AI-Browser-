package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sn0 extends yj5 {
    public final rd0 q;
    public final /* synthetic */ AtomicReferenceArray r;

    public sn0(long j, sn0 sn0Var, rd0 rd0Var, int i) {
        super(j, sn0Var, i);
        this.q = rd0Var;
        this.r = new AtomicReferenceArray(td0.b * 2);
    }

    @Override // com.aibrowser.runtime.yj5
    public final int g() {
        return td0.b;
    }

    @Override // com.aibrowser.runtime.yj5
    public final void h(int i, u21 u21Var) {
        rd0 rd0Var;
        int i2 = td0.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.r.get(i * 2);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof ut6;
            rd0Var = this.q;
            if (z2 || (objL instanceof vt6)) {
                if (k(i, objL, z ? td0.j : td0.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        rd0Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objL == td0.j || objL == td0.k) {
                    break;
                }
                if (objL != td0.g && objL != td0.f) {
                    if (objL == td0.i || objL == td0.d || objL == td0.l) {
                        return;
                    }
                    lw.i("unexpected state: ", objL);
                    return;
                }
            }
        }
        n(i, null);
        if (z) {
            rd0Var.getClass();
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.r;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.r.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            rd0 rd0Var = this.q;
            rd0Var.getClass();
            rd0Var.N((this.n * ((long) td0.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.r.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.r.set((i * 2) + 1, obj);
    }
}
