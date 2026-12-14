package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/xa6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ya6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class xa6 extends sq3 {
    public final rb6 k;
    public final bg6 l;
    public final jc6 m;
    public final boolean n;
    public final x03 o;

    public xa6(rb6 rb6Var, bg6 bg6Var, jc6 jc6Var, boolean z, x03 x03Var) {
        this.k = rb6Var;
        this.l = bg6Var;
        this.m = jc6Var;
        this.n = z;
        this.o = x03Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new ya6(this.k, this.l, this.m, this.n, this.o);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ya6 ya6Var = (ya6) kq3Var;
        rb6 rb6Var = ya6Var.A;
        rb6 rb6Var2 = this.k;
        ya6Var.A = rb6Var2;
        rb6Var2.getClass();
        boolean z = this.n;
        ya6Var.B = z;
        rb6Var2.a.k.setValue(new a96(this.l, this.m, z, !z, this.o.c == 4));
        if (qp2.o(rb6Var, rb6Var2)) {
            return;
        }
        ya6Var.C.e1(rb6Var2.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa6)) {
            return false;
        }
        xa6 xa6Var = (xa6) obj;
        return this.n == xa6Var.n && qp2.o(this.k, xa6Var.k) && qp2.o(this.l, xa6Var.l) && qp2.o(this.m, xa6Var.m) && this.o.equals(xa6Var.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + gt2.h(this.m, (this.l.hashCode() + ((this.k.hashCode() + (Boolean.hashCode(this.n) * 31)) * 31)) * 31, 961);
    }
}
