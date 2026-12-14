package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class pg1 implements z72 {
    public final /* synthetic */ byte k;
    public final qg1 l;
    public final rg1 m;

    public /* synthetic */ pg1(qg1 qg1Var, rg1 rg1Var, byte b) {
        this.k = b;
        this.l = qg1Var;
        this.m = rg1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        rg1 rg1Var = this.m;
        qg1 qg1Var = this.l;
        switch (b) {
            case 0:
                return ko5.C(qg1Var.a.keySet(), rg1Var.o());
            default:
                return ko5.C(qg1Var.b.keySet(), rg1Var.p());
        }
    }
}
