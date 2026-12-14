package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/pm1;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/tm1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class pm1 extends sq3 {
    public static final vm0 p = new vm0((byte) 12);
    public final eh0 k;
    public final boolean l;
    public final boolean m;
    public final p82 n;
    public final p82 o;

    public pm1(eh0 eh0Var, boolean z, boolean z2, oj0 oj0Var, p82 p82Var) {
        this.k = eh0Var;
        this.l = z;
        this.m = z2;
        this.n = oj0Var;
        this.o = p82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        tm1 tm1Var = new tm1(p, this.l, null, c74.k);
        tm1Var.T = this.k;
        tm1Var.U = this.m;
        tm1Var.V = this.n;
        tm1Var.W = this.o;
        return tm1Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        boolean z;
        tm1 tm1Var = (tm1) kq3Var;
        eh0 eh0Var = tm1Var.T;
        eh0 eh0Var2 = this.k;
        if (qp2.o(eh0Var, eh0Var2)) {
            z = false;
        } else {
            tm1Var.T = eh0Var2;
            z = true;
        }
        boolean z2 = z;
        tm1Var.V = this.n;
        tm1Var.W = this.o;
        tm1Var.U = this.m;
        tm1Var.y1(p, this.l, null, c74.k, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pm1.class != obj.getClass()) {
            return false;
        }
        pm1 pm1Var = (pm1) obj;
        return qp2.o(this.k, pm1Var.k) && this.l == pm1Var.l && this.m == pm1Var.m && qp2.o(this.n, pm1Var.n) && qp2.o(this.o, pm1Var.o);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + ((this.o.hashCode() + ((this.n.hashCode() + gt2.f(gt2.f((c74.k.hashCode() + (this.k.hashCode() * 31)) * 31, 961, this.l), 31, this.m)) * 31)) * 31);
    }
}
