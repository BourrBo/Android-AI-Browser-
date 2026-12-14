package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/b76;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/c76;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class b76 extends sq3 {
    public final ve6 k;
    public final k82 l;
    public final k82 m;
    public final k82 n;

    public b76(ve6 ve6Var, k82 k82Var, k82 k82Var2, k82 k82Var3) {
        this.k = ve6Var;
        this.l = k82Var;
        this.m = k82Var2;
        this.n = k82Var3;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new c76(this.k, this.l, this.m, this.n);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        c76 c76Var = (c76) kq3Var;
        c76Var.A.a = null;
        ve6 ve6Var = this.k;
        c76Var.A = ve6Var;
        ve6Var.a = c76Var;
        ve6Var.b = c76Var.x ? se6.m : se6.l;
        c76Var.B = this.l;
        c76Var.C = this.m;
        c76Var.D = this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b76)) {
            return false;
        }
        b76 b76Var = (b76) obj;
        return this.k == b76Var.k && this.l == b76Var.l && this.m == b76Var.m && this.n == b76Var.n;
    }

    public final int hashCode() {
        int iC = l8.c(this.k.hashCode() * 31, 31, this.l);
        k82 k82Var = this.m;
        return this.n.hashCode() + ((iC + (k82Var != null ? k82Var.hashCode() : 0)) * 31);
    }
}
