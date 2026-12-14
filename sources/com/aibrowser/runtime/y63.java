package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/y63;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/z63;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y63 extends sq3 {
    public final float k;
    public final boolean l;

    public y63(float f, boolean z) {
        this.k = f;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        z63 z63Var = new z63();
        z63Var.y = this.k;
        z63Var.z = this.l;
        return z63Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        z63 z63Var = (z63) kq3Var;
        z63Var.y = this.k;
        z63Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        y63 y63Var = obj instanceof y63 ? (y63) obj : null;
        return y63Var != null && this.k == y63Var.k && this.l == y63Var.l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l) + (Float.hashCode(this.k) * 31);
    }
}
