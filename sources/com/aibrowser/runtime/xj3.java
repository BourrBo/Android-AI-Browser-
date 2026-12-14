package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xj3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ yj3 l;

    public /* synthetic */ xj3(yj3 yj3Var, byte b) {
        this.k = b;
        this.l = yj3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        yj3 yj3Var = this.l;
        switch (b) {
            case 0:
                yj3Var.g1();
                return nm6.a;
            case 1:
                return new c34(yj3Var.M);
            default:
                o53 o53Var = (o53) yj3Var.K.getValue();
                return new c34(o53Var != null ? o53Var.R(0L) : 9205357640488583168L);
        }
    }
}
