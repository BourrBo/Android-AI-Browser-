package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/az6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/bz6;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class az6 extends sq3 {
    public final float k;
    public final Object l;

    public az6(float f, Object obj) {
        this.k = f;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        bz6 bz6Var = new bz6();
        bz6Var.y = this.k;
        bz6Var.z = this.l;
        return bz6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        bz6 bz6Var = (bz6) kq3Var;
        bz6Var.y = this.k;
        bz6Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof az6)) {
            return false;
        }
        az6 az6Var = (az6) obj;
        return az6Var.k == this.k && qp2.o(az6Var.l, this.l);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.k) * 31;
        Object obj = this.l;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
