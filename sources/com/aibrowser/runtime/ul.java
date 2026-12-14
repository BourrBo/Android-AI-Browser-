package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ul extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ wl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ul(wl wlVar, byte b) {
        super(1);
        this.l = b;
        this.m = wlVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        wl wlVar = this.m;
        switch (b) {
            case 0:
                um4 um4Var = wlVar.C;
                um4Var.getClass();
                long j = wlVar.E;
                tm4.g((tm4) obj, um4Var, wlVar.A.b.a((((long) um4Var.k) << 32) | (4294967295L & ((long) um4Var.l)), j, p53.k));
                break;
            default:
                um4 um4Var2 = wlVar.B;
                um4Var2.getClass();
                long j2 = wlVar.D;
                tm4.g((tm4) obj, um4Var2, wlVar.A.b.a((((long) um4Var2.k) << 32) | (4294967295L & ((long) um4Var2.l)), j2, p53.k));
                break;
        }
        return nm6Var;
    }
}
