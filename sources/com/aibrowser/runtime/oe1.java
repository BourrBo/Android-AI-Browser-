package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class oe1 implements z72 {
    public final /* synthetic */ byte k;
    public final qe1 l;

    public /* synthetic */ oe1(qe1 qe1Var, byte b) {
        this.k = b;
        this.l = qe1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        qe1 qe1Var = this.l;
        switch (b) {
            case 0:
                return new pe1(qe1Var);
            default:
                return cn7.b(qe1Var, qe1Var.X());
        }
    }
}
