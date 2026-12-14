package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w65 implements zj1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a75 b;

    public /* synthetic */ w65(a75 a75Var, byte b) {
        this.a = b;
        this.b = a75Var;
    }

    @Override // com.aibrowser.runtime.zj1
    public final double b(double d) {
        byte b = this.a;
        a75 a75Var = this.b;
        switch (b) {
            case 0:
                return et2.m(a75Var.k.b(d), a75Var.e, a75Var.f);
            default:
                return a75Var.n.b(et2.m(d, a75Var.e, a75Var.f));
        }
    }
}
