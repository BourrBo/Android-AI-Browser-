package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xs8 implements os8 {
    public final c73 a;
    public final ns8 b;

    public xs8(Context context, ns8 ns8Var) {
        this.b = ns8Var;
        cg0 cg0Var = cg0.e;
        bh6.b(context);
        os5 os5VarC = bh6.a().c(cg0Var);
        if (cg0.d.contains(new cr1("json"))) {
            new c73(new zi8(os5VarC, (byte) 4));
        }
        this.a = new c73(new zi8(os5VarC, (byte) 5));
    }

    @Override // com.aibrowser.runtime.os8
    public final void a(xk xkVar) {
        this.b.getClass();
        ((ah6) this.a.get()).a(xkVar.l ? new wz(xkVar.c(), ot4.k) : new wz(xkVar.c(), ot4.l));
    }
}
