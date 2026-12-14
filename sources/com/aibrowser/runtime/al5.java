package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class al5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bl5 l;

    public /* synthetic */ al5(bl5 bl5Var, byte b) {
        this.k = b;
        this.l = bl5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        bl5 bl5Var = this.l;
        switch (b) {
            case 0:
                return (o53) bl5Var.d.l;
            case 1:
                return (pb6) bl5Var.d.m;
            case 2:
                return (fa3) bl5Var.d.n;
            default:
                return (o53) bl5Var.d.l;
        }
    }
}
