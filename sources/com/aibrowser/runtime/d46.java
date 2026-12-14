package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d46 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ e46 l;
    public final /* synthetic */ f46 m;

    public /* synthetic */ d46(e46 e46Var, f46 f46Var, byte b) {
        this.k = b;
        this.l = e46Var;
        this.m = f46Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        f46 f46Var = this.m;
        e46 e46Var = this.l;
        va5 va5Var = (va5) obj;
        switch (b) {
            case 0:
                va5Var.getClass();
                e46Var.b.H(va5Var, f46Var);
                break;
            default:
                va5Var.getClass();
                e46Var.c.Q(va5Var, f46Var);
                break;
        }
        return nm6Var;
    }
}
