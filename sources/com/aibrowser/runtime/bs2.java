package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class bs2 implements z72 {
    public final /* synthetic */ byte k;
    public final ur2 l;

    public /* synthetic */ bs2(ur2 ur2Var, byte b) {
        this.k = b;
        this.l = ur2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        ur2 ur2Var = this.l;
        switch (b) {
            case 0:
                return new eb1(ur2Var.o);
            default:
                return jm8.a(ur2Var, false);
        }
    }
}
