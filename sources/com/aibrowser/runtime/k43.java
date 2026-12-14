package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k43 extends d43 implements wz2 {
    public final l43 n;

    public k43(l43 l43Var) {
        this.n = l43Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return this.n.get(obj);
    }

    @Override // com.aibrowser.runtime.sz2
    public final yz2 S() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.c43
    public final m43 V() {
        return this.n;
    }
}
