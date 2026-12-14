package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ot0 implements lq3 {
    public final lq3 k;
    public final lq3 l;

    public ot0(lq3 lq3Var, lq3 lq3Var2) {
        this.k = lq3Var;
        this.l = lq3Var2;
    }

    @Override // com.aibrowser.runtime.lq3
    public final boolean c(k82 k82Var) {
        return this.k.c(k82Var) && this.l.c(k82Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ot0)) {
            return false;
        }
        ot0 ot0Var = (ot0) obj;
        return this.k.equals(ot0Var.k) && qp2.o(this.l, ot0Var.l);
    }

    @Override // com.aibrowser.runtime.lq3
    public final Object g(o82 o82Var, Object obj) {
        return this.l.g(o82Var, this.k.g(o82Var, obj));
    }

    public final int hashCode() {
        return (this.l.hashCode() * 31) + this.k.hashCode();
    }

    public final String toString() {
        StringBuilder sb = (StringBuilder) g(new gk((byte) 9), new StringBuilder("["));
        sb.append("]");
        return sb.toString();
    }
}
