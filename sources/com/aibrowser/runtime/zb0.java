package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zb0 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ uk l;
    public final /* synthetic */ zs5 m;
    public final /* synthetic */ r46 n;

    public /* synthetic */ zb0(uk ukVar, zs5 zs5Var, r46 r46Var, byte b) {
        this.k = b;
        this.l = ukVar;
        this.m = zs5Var;
        this.n = r46Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        r46 r46Var = this.n;
        zs5 zs5Var = this.m;
        uk ukVar = this.l;
        switch (b) {
            case 0:
                if (ukVar != null) {
                    ukVar.m(zs5Var.a, false);
                }
                r46.k(r46Var, null, null, 5);
                break;
            default:
                if (ukVar != null) {
                    ukVar.m(zs5Var.a, false);
                }
                r46.k(r46Var, null, null, 5);
                break;
        }
        return nm6Var;
    }
}
