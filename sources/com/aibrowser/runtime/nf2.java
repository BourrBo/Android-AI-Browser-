package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nf2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;
    public final /* synthetic */ k82 m;

    public /* synthetic */ nf2(k82 k82Var, k82 k82Var2, byte b) {
        this.k = b;
        this.l = k82Var;
        this.m = k82Var2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.m;
        k82 k82Var2 = this.l;
        switch (b) {
            case 0:
                aa0 aa0Var = (aa0) obj;
                aa0Var.getClass();
                if (aa0Var instanceof z90) {
                    k82Var2.A(((z90) aa0Var).a);
                    return nm6Var;
                }
                if (aa0Var instanceof y90) {
                    k82Var.A(((y90) aa0Var).a);
                    return nm6Var;
                }
                bv1.p();
                return null;
            default:
                k82Var2.A(new m73(k82Var, (b65) obj, (byte) 6));
                return nm6Var;
        }
    }
}
