package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/je2;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ke2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class je2 extends sq3 {
    public final jc6 k;
    public final int l;
    public final int m;

    public je2(jc6 jc6Var, int i, int i2) {
        this.k = jc6Var;
        this.l = i;
        this.m = i2;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        ke2 ke2Var = new ke2();
        ke2Var.y = this.k;
        ke2Var.z = this.l;
        ke2Var.A = this.m;
        ke2Var.C = -1;
        ke2Var.D = -1;
        return ke2Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ke2 ke2Var = (ke2) kq3Var;
        jc6 jc6Var = ke2Var.y;
        jc6 jc6Var2 = this.k;
        boolean zO = qp2.o(jc6Var, jc6Var2);
        int i = this.l;
        int i2 = this.m;
        if (zO && ke2Var.z == i && ke2Var.A == i2) {
            return;
        }
        ke2Var.y = jc6Var2;
        ke2Var.z = i;
        ke2Var.A = i2;
        ke2Var.E = ip2.H(jc6Var2, t60.Q(ke2Var).J);
        ke2Var.B = true;
        ip2.y(ke2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof je2)) {
            return false;
        }
        je2 je2Var = (je2) obj;
        return qp2.o(this.k, je2Var.k) && this.l == je2Var.l && this.m == je2Var.m;
    }

    public final int hashCode() {
        return (((this.k.hashCode() * 31) + this.l) * 31) + this.m;
    }
}
