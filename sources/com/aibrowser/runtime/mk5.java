package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/mk5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/nk5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class mk5 extends sq3 {
    public final an k;
    public final jc6 l;
    public final g42 m;
    public final k82 n;
    public final int o;
    public final boolean p;
    public final int q;
    public final int r;
    public final bl5 s;

    public mk5(an anVar, jc6 jc6Var, g42 g42Var, k82 k82Var, int i, boolean z, int i2, int i3, bl5 bl5Var) {
        this.k = anVar;
        this.l = jc6Var;
        this.m = g42Var;
        this.n = k82Var;
        this.o = i;
        this.p = z;
        this.q = i2;
        this.r = i3;
        this.s = bl5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new nk5(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        boolean z;
        bl5 bl5Var;
        bl5 bl5Var2;
        nk5 nk5Var = (nk5) kq3Var;
        h66 h66Var = nk5Var.B;
        jc6 jc6Var = h66Var.z;
        jc6 jc6Var2 = this.l;
        if (jc6Var2 != jc6Var) {
            if (!jc6Var2.a.b(jc6Var.a)) {
                z = true;
            }
            boolean zJ1 = h66Var.j1(this.k);
            boolean zI1 = nk5Var.B.i1(jc6Var2, this.r, this.q, this.p, this.m, this.o);
            k82 k82Var = this.n;
            bl5Var = this.s;
            h66Var.e1(z, zJ1, zI1, h66Var.h1(k82Var, bl5Var));
            if (nk5Var.C && bl5Var != (bl5Var2 = nk5Var.A)) {
                if (bl5Var2 != null) {
                    bl5Var2.c();
                }
                bl5Var.b();
            }
            bl5Var.d = oz5.c(bl5Var.d, null, null, nk5Var.h1(), 3);
            nk5Var.A = bl5Var;
            ip2.y(nk5Var);
        }
        jc6Var2.getClass();
        z = false;
        boolean zJ2 = h66Var.j1(this.k);
        boolean zI2 = nk5Var.B.i1(jc6Var2, this.r, this.q, this.p, this.m, this.o);
        k82 k82Var2 = this.n;
        bl5Var = this.s;
        h66Var.e1(z, zJ2, zI2, h66Var.h1(k82Var2, bl5Var));
        if (nk5Var.C) {
            if (bl5Var2 != null) {
                bl5Var2.c();
            }
            bl5Var.b();
        }
        bl5Var.d = oz5.c(bl5Var.d, null, null, nk5Var.h1(), 3);
        nk5Var.A = bl5Var;
        ip2.y(nk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mk5) {
            mk5 mk5Var = (mk5) obj;
            return this.k.equals(mk5Var.k) && qp2.o(this.l, mk5Var.l) && qp2.o(this.m, mk5Var.m) && this.n == mk5Var.n && this.o == mk5Var.o && this.p == mk5Var.p && this.q == mk5Var.q && this.r == mk5Var.r && this.s == mk5Var.s;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.m.hashCode() + gt2.h(this.l, this.k.hashCode() * 31, 31)) * 31;
        k82 k82Var = this.n;
        return (this.s.hashCode() + ((((gt2.f(ps4.b(this.o, (iHashCode + (k82Var != null ? k82Var.hashCode() : 0)) * 31, 31), 31, this.p) + this.q) * 31) + this.r) * 29791)) * 961;
    }
}
