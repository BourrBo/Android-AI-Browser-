package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/r03;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/t03;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r03 extends sq3 {
    public final k82 k;
    public final k82 l;

    public r03(k82 k82Var, k82 k82Var2) {
        this.k = k82Var;
        this.l = k82Var2;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        t03 t03Var = new t03();
        t03Var.y = this.k;
        t03Var.z = this.l;
        return t03Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        t03 t03Var = (t03) kq3Var;
        t03Var.y = this.k;
        t03Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r03)) {
            return false;
        }
        r03 r03Var = (r03) obj;
        return this.k == r03Var.k && this.l == r03Var.l;
    }

    public final int hashCode() {
        k82 k82Var = this.k;
        int iHashCode = (k82Var != null ? k82Var.hashCode() : 0) * 31;
        k82 k82Var2 = this.l;
        return iHashCode + (k82Var2 != null ? k82Var2.hashCode() : 0);
    }
}
