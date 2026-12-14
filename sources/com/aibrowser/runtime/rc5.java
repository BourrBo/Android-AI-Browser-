package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rc5 implements nc5 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ k82 l;

    public rc5(o82 o82Var, k82 k82Var) {
        this.k = o82Var;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.nc5
    public final Object b(Object obj) {
        return this.l.A(obj);
    }

    @Override // com.aibrowser.runtime.nc5
    public final Object d(qb5 qb5Var, Object obj) {
        return this.k.invoke(qb5Var, obj);
    }
}
