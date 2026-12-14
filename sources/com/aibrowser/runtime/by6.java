package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/by6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/dy6;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class by6 extends sq3 {
    public final ai1 k;
    public final o82 l;
    public final Object m;

    public by6(ai1 ai1Var, o82 o82Var, Object obj) {
        this.k = ai1Var;
        this.l = o82Var;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        dy6 dy6Var = new dy6();
        dy6Var.y = this.k;
        dy6Var.z = this.l;
        return dy6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        dy6 dy6Var = (dy6) kq3Var;
        dy6Var.y = this.k;
        dy6Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || by6.class != obj.getClass()) {
            return false;
        }
        by6 by6Var = (by6) obj;
        return this.k == by6Var.k && this.m.equals(by6Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + gt2.f(this.k.hashCode() * 31, 31, false);
    }
}
