package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class mz5 implements z72 {
    public final /* synthetic */ byte k;
    public final nz5 l;

    public /* synthetic */ mz5(nz5 nz5Var, byte b) {
        this.k = b;
        this.l = nz5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nz5 nz5Var = this.l;
        switch (b) {
            case 0:
                hg1 hg1Var = nz5Var.b;
                return qp2.W(lf8.f(hg1Var), lf8.g(hg1Var));
            default:
                return nz5Var.c ? qp2.X(lf8.e(nz5Var.b)) : lq1.k;
        }
    }
}
