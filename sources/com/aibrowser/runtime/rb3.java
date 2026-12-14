package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rb3 extends g91 {
    public static final /* synthetic */ yz2[] r = {new xu4(rb3.class, "fragments", "getFragments()Ljava/util/List;", 0), new xu4(rb3.class, "empty", "getEmpty()Z", 0)};
    public final yq3 m;
    public final c62 n;
    public final ai3 o;
    public final ai3 p;
    public final xb3 q;

    /* JADX WARN: Illegal instructions before constructor call */
    public rb3(yq3 yq3Var, c62 c62Var, ci3 ci3Var) {
        ci3Var.getClass();
        vn vnVar = pm8.m;
        d62 d62Var = c62Var.a;
        super(vnVar, d62Var.c() ? d62.e : d62Var.g());
        this.m = yq3Var;
        this.n = c62Var;
        this.o = new ai3(ci3Var, new qb3(this, (byte) 0));
        this.p = new ai3(ci3Var, new qb3(this, (byte) 1));
        this.q = new xb3(ci3Var, new qb3(this, (byte) 2));
    }

    public final boolean equals(Object obj) {
        rb3 rb3Var = obj instanceof rb3 ? (rb3) obj : null;
        return rb3Var != null && qp2.o(this.n, rb3Var.n) && qp2.o(this.m, rb3Var.m);
    }

    public final int hashCode() {
        return this.n.hashCode() + (this.m.hashCode() * 31);
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        c62 c62Var = this.n;
        if (c62Var.a.c()) {
            return null;
        }
        return this.m.N(c62Var.b());
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.c(this, obj);
    }
}
