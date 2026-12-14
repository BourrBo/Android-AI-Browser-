package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/aibrowser/runtime/tq0;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/t11;", "Lcom/aibrowser/runtime/im5;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class tq0 extends sq3 implements im5 {
    public final k82 k;

    public tq0(k82 k82Var) {
        this.k = k82Var;
    }

    @Override // com.aibrowser.runtime.im5
    public final hm5 N0() {
        hm5 hm5Var = new hm5();
        hm5Var.m = false;
        hm5Var.n = true;
        this.k.A(hm5Var);
        return hm5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new t11(this.k, false, true);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((t11) kq3Var).A = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tq0) {
            return this.k == ((tq0) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
