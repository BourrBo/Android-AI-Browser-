package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class af1 implements z72 {
    public final /* synthetic */ byte k;
    public final cf1 l;

    public /* synthetic */ af1(cf1 cf1Var, byte b) {
        this.k = b;
        this.l = cf1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        cf1 cf1Var = this.l;
        switch (b) {
            case 0:
                return cf1Var.U(cf1Var.l);
            default:
                return cf1Var;
        }
    }
}
