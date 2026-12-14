package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/s53;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/t53;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class s53 extends sq3 {
    public final String k;

    public s53(String str) {
        this.k = str;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        t53 t53Var = new t53();
        t53Var.y = this.k;
        return t53Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((t53) kq3Var).y = this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s53) && this.k.equals(((s53) obj).k);
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + ((Object) this.k) + ")";
    }
}
