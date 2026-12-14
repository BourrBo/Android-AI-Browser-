package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/p00;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/o00;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p00 extends sq3 {
    public o00 k;
    public du0 l;

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new o00(this);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final Object f(h11 h11Var) throws Throwable {
        du0 du0VarI = this.l;
        if (du0VarI == null) {
            du0VarI = qp2.i();
            this.l = du0VarI;
            o00 o00Var = this.k;
            if (o00Var != null && o00Var.x) {
                o00Var.y = ys8.a(o00Var, new v(o00Var, o00Var.z, (byte) 10));
            }
        }
        Object objP = du0VarI.p(h11Var);
        return objP == e31.k ? objP : nm6.a;
    }

    public final int hashCode() {
        return 234;
    }
}
