package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k83 implements wn {
    public final o k;
    public final xq2 l;
    public final boolean m;
    public final el1 n;

    public k83(o oVar, xq2 xq2Var, boolean z) {
        oVar.getClass();
        xq2Var.getClass();
        this.k = oVar;
        this.l = xq2Var;
        this.m = z;
        this.n = ((is2) oVar.l).a.c(new m(this, (byte) 19));
    }

    @Override // com.aibrowser.runtime.wn
    public final jn H(c62 c62Var) {
        jn jnVar;
        c62Var.getClass();
        xq2 xq2Var = this.l;
        q15 q15VarA = xq2Var.a(c62Var);
        if (q15VarA != null && (jnVar = (jn) this.n.A(q15VarA)) != null) {
            return jnVar;
        }
        cv3 cv3Var = wq2.a;
        return wq2.a(c62Var, xq2Var, this.k);
    }

    @Override // com.aibrowser.runtime.wn
    public final /* bridge */ boolean J(c62 c62Var) {
        return v78.b(this, c62Var);
    }

    @Override // com.aibrowser.runtime.wn
    public final boolean isEmpty() {
        return this.l.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        xq2 xq2Var = this.l;
        os0 os0VarX0 = is0.x0(xq2Var.getAnnotations());
        el1 el1Var = this.n;
        el1Var.getClass();
        eg6 eg6Var = new eg6(os0VarX0, el1Var);
        cv3 cv3Var = wq2.a;
        return new ez1(new fz1(hn5.J(ix.r0(new fn5[]{eg6Var, new lx(wq2.a(dy5.m, xq2Var, this.k), (byte) 3)})), false, new uc5((byte) 28)));
    }
}
