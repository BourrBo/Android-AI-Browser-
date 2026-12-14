package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class sr2 implements z72 {
    public final /* synthetic */ byte k;
    public final tr2 l;

    public /* synthetic */ sr2(tr2 tr2Var, byte b) {
        this.k = b;
        this.l = tr2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        tr2 tr2Var = this.l;
        switch (b) {
            case 0:
                return im8.a(tr2Var, true);
            case 1:
                return t25.e(tr2Var) ? im8.a(tr2Var, false) : tr2Var.r();
            default:
                return vd8.h(tr2Var.V(), tr2Var);
        }
    }
}
