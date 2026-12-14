package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/i10;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/j10;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i10 extends sq3 {
    public final long k;
    public final ed0 l;
    public final bq5 m;

    public i10(long j, ed0 ed0Var, bq5 bq5Var, int i) {
        j = (i & 1) != 0 ? ps0.g : j;
        ed0Var = (i & 2) != 0 ? null : ed0Var;
        this.k = j;
        this.l = ed0Var;
        this.m = bq5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        j10 j10Var = new j10();
        j10Var.y = this.k;
        j10Var.z = this.l;
        j10Var.A = 1.0f;
        j10Var.B = this.m;
        j10Var.C = 9205357640488583168L;
        return j10Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        j10 j10Var = (j10) kq3Var;
        j10Var.y = this.k;
        j10Var.z = this.l;
        j10Var.A = 1.0f;
        bq5 bq5Var = j10Var.B;
        bq5 bq5Var2 = this.m;
        if (!qp2.o(bq5Var, bq5Var2)) {
            j10Var.B = bq5Var2;
            hw2.q(j10Var);
        }
        t60.D(j10Var);
    }

    public final boolean equals(Object obj) {
        i10 i10Var = obj instanceof i10 ? (i10) obj : null;
        if (i10Var == null) {
            return false;
        }
        long j = i10Var.k;
        int i = ps0.h;
        return pl6.a(this.k, j) && qp2.o(this.l, i10Var.l) && qp2.o(this.m, i10Var.m);
    }

    public final int hashCode() {
        int i = ps0.h;
        int iHashCode = Long.hashCode(this.k) * 31;
        ed0 ed0Var = this.l;
        return this.m.hashCode() + l8.b(1.0f, (iHashCode + (ed0Var != null ? ed0Var.hashCode() : 0)) * 31, 31);
    }
}
