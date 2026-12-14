package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/p32;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/r32;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class p32 extends sq3 {
    public final o32 k;

    public p32(o32 o32Var) {
        this.k = o32Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        r32 r32Var = new r32();
        r32Var.y = this.k;
        return r32Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        r32 r32Var = (r32) kq3Var;
        r32Var.y.a.j(r32Var);
        o32 o32Var = this.k;
        r32Var.y = o32Var;
        o32Var.a.b(r32Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p32) && qp2.o(this.k, ((p32) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.k + ")";
    }
}
