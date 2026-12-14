package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class at1 extends a53 implements o82 {
    public final /* synthetic */ pg6 l;
    public final /* synthetic */ z72 m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(pg6 pg6Var, z72 z72Var, int i) {
        super(2);
        this.l = pg6Var;
        this.m = z72Var;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = hw2.z(this.n | 1);
        jt1.a(this.l, this.m, (z92) obj, iZ);
        return nm6.a;
    }
}
