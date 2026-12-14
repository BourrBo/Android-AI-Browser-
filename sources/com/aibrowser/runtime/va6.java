package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/va6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/wa6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class va6 extends sq3 {
    public final jc6 k;

    public va6(jc6 jc6Var) {
        this.k = jc6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new wa6(this.k);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        wa6 wa6Var = (wa6) kq3Var;
        wa6Var.getClass();
        jc6 jc6VarH = ip2.H(this.k, t60.Q(wa6Var).J);
        wa6Var.e1(jc6VarH, (g42) t60.s(wa6Var, ay0.k));
        ua6 ua6Var = wa6Var.A;
        if (ua6Var != null) {
            ua6.a(ua6Var, null, null, jc6VarH, 23);
            ip2.y(wa6Var);
        } else {
            ul2.b("Min size state is not set.");
            lw.m();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va6)) {
            return false;
        }
        return qp2.o(this.k, ((va6) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
