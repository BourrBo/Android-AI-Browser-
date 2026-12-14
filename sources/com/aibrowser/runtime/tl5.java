package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tl5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ z72 m;

    public /* synthetic */ tl5(z72 z72Var, z72 z72Var2, byte b) {
        this.k = b;
        this.l = z72Var;
        this.m = z72Var2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        z72 z72Var = this.m;
        z72 z72Var2 = this.l;
        z66 z66Var = (z66) obj;
        switch (b) {
            case 0:
                z72Var2.a();
                if (z72Var != null ? ((Boolean) z72Var.a()).booleanValue() : true) {
                    z66Var.close();
                }
                break;
            default:
                z72Var2.a();
                if (z72Var != null ? ((Boolean) z72Var.a()).booleanValue() : true) {
                    z66Var.close();
                }
                break;
        }
        return nm6Var;
    }
}
