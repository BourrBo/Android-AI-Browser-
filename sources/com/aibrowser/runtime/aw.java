package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/aibrowser/runtime/aw;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/t11;", "Lcom/aibrowser/runtime/im5;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class aw extends sq3 implements im5 {
    public final boolean k;
    public final k82 l;

    public aw(k82 k82Var, boolean z) {
        this.k = z;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.im5
    public final hm5 N0() {
        hm5 hm5Var = new hm5();
        hm5Var.m = this.k;
        this.l.A(hm5Var);
        return hm5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new t11(this.l, this.k, false);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        t11 t11Var = (t11) kq3Var;
        t11Var.y = this.k;
        t11Var.A = this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw)) {
            return false;
        }
        aw awVar = (aw) obj;
        return this.k == awVar.k && this.l == awVar.l;
    }

    public final int hashCode() {
        return this.l.hashCode() + (Boolean.hashCode(this.k) * 31);
    }
}
