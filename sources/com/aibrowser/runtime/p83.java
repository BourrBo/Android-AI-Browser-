package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class p83 implements k82 {
    public final /* synthetic */ byte k;
    public final q83 l;

    public /* synthetic */ p83(q83 q83Var, byte b) {
        this.k = b;
        this.l = q83Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        q83 q83Var = this.l;
        cv3 cv3Var = (cv3) obj;
        switch (b) {
            case 0:
                cv3Var.getClass();
                return q83Var.N(cv3Var);
            default:
                cv3Var.getClass();
                return q83Var.O(cv3Var);
        }
    }
}
