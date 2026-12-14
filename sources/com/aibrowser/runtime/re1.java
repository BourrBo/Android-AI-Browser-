package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class re1 implements z72 {
    public final /* synthetic */ byte k;
    public final te1 l;

    public /* synthetic */ re1(te1 te1Var, byte b) {
        this.k = b;
        this.l = te1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        te1 te1Var = this.l;
        switch (b) {
            case 0:
                return new se1(te1Var);
            default:
                return te1Var.X();
        }
    }
}
