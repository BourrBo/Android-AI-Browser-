package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fb1 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ uy5 l;

    public /* synthetic */ fb1(uy5 uy5Var, byte b) {
        this.k = b;
        this.l = uy5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        uy5 uy5Var = this.l;
        switch (b) {
            case 0:
                zm1 zm1Var = (zm1) obj;
                long j = ((ps0) uy5Var.getValue()).a;
                if (!pl6.a(j, ps0.g)) {
                    zm1.j(zm1Var, j, 0L, 0L, 0.0f, 126);
                }
                break;
            default:
                ((p65) obj).c(((Number) uy5Var.getValue()).floatValue());
                break;
        }
        return nm6Var;
    }
}
