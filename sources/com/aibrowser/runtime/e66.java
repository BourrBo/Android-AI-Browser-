package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/e66;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/h66;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e66 extends sq3 {
    public final an k;
    public final jc6 l;
    public final g42 m;
    public final k82 n;
    public final int o;
    public final boolean p;
    public final int q;
    public final int r;

    public e66(an anVar, jc6 jc6Var, g42 g42Var, k82 k82Var, int i, boolean z, int i2, int i3) {
        this.k = anVar;
        this.l = jc6Var;
        this.m = g42Var;
        this.n = k82Var;
        this.o = i;
        this.p = z;
        this.q = i2;
        this.r = i3;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new h66(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, null);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        boolean z;
        h66 h66Var = (h66) kq3Var;
        jc6 jc6Var = h66Var.z;
        jc6 jc6Var2 = this.l;
        if (jc6Var2 != jc6Var) {
            if (!jc6Var2.a.b(jc6Var.a)) {
                z = true;
            }
            h66Var.e1(z, h66Var.j1(this.k), h66Var.i1(this.l, this.r, this.q, this.p, this.m, this.o), h66Var.h1(this.n, null));
        }
        jc6Var2.getClass();
        z = false;
        h66Var.e1(z, h66Var.j1(this.k), h66Var.i1(this.l, this.r, this.q, this.p, this.m, this.o), h66Var.h1(this.n, null));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e66)) {
            return false;
        }
        e66 e66Var = (e66) obj;
        return this.k.equals(e66Var.k) && qp2.o(this.l, e66Var.l) && qp2.o(this.m, e66Var.m) && this.n == e66Var.n && this.o == e66Var.o && this.p == e66Var.p && this.q == e66Var.q && this.r == e66Var.r;
    }

    public final int hashCode() {
        int iHashCode = (this.m.hashCode() + gt2.h(this.l, this.k.hashCode() * 31, 31)) * 31;
        k82 k82Var = this.n;
        return (((gt2.f(ps4.b(this.o, (iHashCode + (k82Var != null ? k82Var.hashCode() : 0)) * 31, 31), 31, this.p) + this.q) * 31) + this.r) * 28629151;
    }
}
