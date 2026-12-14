package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class ng1 implements z72 {
    public final /* synthetic */ byte k;
    public final z72 l;

    public /* synthetic */ ng1(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        z72 z72Var = this.l;
        switch (b) {
            case 0:
                return is0.n1((Iterable) z72Var.a());
            default:
                um3 um3Var = (um3) z72Var.a();
                return um3Var instanceof xb3 ? ((xb3) um3Var).h() : um3Var;
        }
    }
}
