package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vz7 extends ej7 {
    public final /* synthetic */ com.google.android.gms.common.internal.a g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz7(com.google.android.gms.common.internal.a aVar, int i) {
        super(aVar, i, null);
        this.g = aVar;
    }

    @Override // com.aibrowser.runtime.ej7
    public final void a(uy0 uy0Var) {
        this.g.i.k(uy0Var);
        System.currentTimeMillis();
    }

    @Override // com.aibrowser.runtime.ej7
    public final boolean b() {
        this.g.i.k(uy0.o);
        return true;
    }
}
