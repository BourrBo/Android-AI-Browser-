package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class ue1 implements z72 {
    public final /* synthetic */ byte k;
    public final we1 l;

    public /* synthetic */ ue1(we1 we1Var, byte b) {
        this.k = b;
        this.l = we1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        we1 we1Var = this.l;
        switch (b) {
            case 0:
                return new ve1(we1Var);
            default:
                return we1Var.X();
        }
    }
}
