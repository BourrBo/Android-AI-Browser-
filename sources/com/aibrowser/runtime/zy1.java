package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/zy1;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/az1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class zy1 extends sq3 {
    public final ai1 k;
    public final float l;

    public zy1(ai1 ai1Var, float f) {
        this.k = ai1Var;
        this.l = f;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        az1 az1Var = new az1();
        az1Var.y = this.k;
        az1Var.z = this.l;
        return az1Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        az1 az1Var = (az1) kq3Var;
        az1Var.y = this.k;
        az1Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy1)) {
            return false;
        }
        zy1 zy1Var = (zy1) obj;
        return this.k == zy1Var.k && this.l == zy1Var.l;
    }

    public final int hashCode() {
        return Float.hashCode(this.l) + (this.k.hashCode() * 31);
    }
}
