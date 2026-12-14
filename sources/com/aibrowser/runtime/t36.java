package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/t36;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/u36;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t36 extends sq3 {
    public final k82 k;

    public t36(k82 k82Var) {
        this.k = k82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        u36 u36Var = new u36(rl3.P);
        u36Var.B = this.k;
        return u36Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        u36 u36Var = (u36) kq3Var;
        k82 k82Var = u36Var.B;
        k82 k82Var2 = this.k;
        if (k82Var != k82Var2) {
            u36Var.B = k82Var2;
            qw6 qw6Var = u36Var.C;
            if (qw6Var != null) {
                jv6 jv6Var = (jv6) k82Var2.A(qw6Var);
                if (qp2.o(jv6Var, u36Var.A)) {
                    return;
                }
                u36Var.A = jv6Var;
                u36Var.f1();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t36) {
            return this.k == ((t36) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
