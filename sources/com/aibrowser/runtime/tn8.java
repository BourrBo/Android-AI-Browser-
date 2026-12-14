package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tn8 extends g83 {
    public final ip3 b;

    public tn8(ip3 ip3Var) {
        super((byte) 0);
        this.b = ip3Var;
    }

    @Override // com.aibrowser.runtime.g83
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        bc6 bc6Var = (bc6) obj;
        ws8 ws8VarB = ys8.b(bc6Var.b());
        Context contextB = this.b.b();
        kc2.c().getClass();
        return new cc6(ws8VarB, (kc2.a(contextB) >= 204700000 || bc6Var.a()) ? new tq7(contextB, bc6Var, ws8VarB) : new ld1(contextB), bc6Var);
    }
}
