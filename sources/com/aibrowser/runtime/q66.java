package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q66 implements n66 {
    public final long k;
    public final /* synthetic */ s66 l;

    public q66(s66 s66Var, long j) {
        this.l = s66Var;
        this.k = j;
    }

    @Override // com.aibrowser.runtime.n66
    public final c15 H(o53 o53Var) {
        return fo2.c(U(o53Var), 0L);
    }

    @Override // com.aibrowser.runtime.n66
    public final m66 T() {
        return f68.a(this.l);
    }

    @Override // com.aibrowser.runtime.n66
    public final long U(o53 o53Var) {
        o53 o53Var2 = (o53) this.l.B.getValue();
        if (o53Var2 != null) {
            if (o53Var2.s()) {
                return o53Var.P(o53Var2.D(this.k));
            }
            return 0L;
        }
        ul2.d("Tried to open context menu before the anchor was placed.");
        bv1.t();
        return 0L;
    }
}
