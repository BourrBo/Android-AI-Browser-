package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class it1 extends a53 implements k82 {
    public final /* synthetic */ boolean l;
    public final /* synthetic */ z72 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(boolean z, z72 z72Var) {
        super(1);
        this.l = z;
        this.m = z72Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        ((p65) obj).e(!this.l && ((Boolean) this.m.a()).booleanValue());
        return nm6.a;
    }
}
