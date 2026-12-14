package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zy0 extends rj3 {
    public final /* synthetic */ az0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy0(az0 az0Var) {
        super(25);
        this.g = az0Var;
    }

    @Override // com.aibrowser.runtime.rj3
    public final Object a(Object obj) {
        return this.g.k.d0((String) obj);
    }

    @Override // com.aibrowser.runtime.rj3
    public final void b(Object obj, Object obj2, Object obj3) throws Exception {
        ((String) obj).getClass();
        ((ab5) obj2).close();
    }
}
