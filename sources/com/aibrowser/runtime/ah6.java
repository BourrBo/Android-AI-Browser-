package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ah6 {
    public final h00 a;
    public final cr1 b;
    public final cg6 c;
    public final bh6 d;

    public ah6(h00 h00Var, cr1 cr1Var, cg6 cg6Var, bh6 bh6Var) {
        this.a = h00Var;
        this.b = cr1Var;
        this.c = cg6Var;
        this.d = bh6Var;
    }

    public final void a(wz wzVar) {
        bh6 bh6Var = this.d;
        ab1 ab1Var = bh6Var.c;
        ot4 ot4Var = wzVar.b;
        h00 h00Var = this.a;
        String str = h00Var.a;
        if (str == null) {
            zu3.f("Null backendName");
            return;
        }
        h00 h00Var2 = new h00(str, h00Var.b, ot4Var);
        lc lcVar = new lc();
        lcVar.p = new HashMap();
        lcVar.n = Long.valueOf(bh6Var.a.a());
        lcVar.o = Long.valueOf(bh6Var.b.a());
        lcVar.k = "FIREBASE_ML_SDK";
        lcVar.m = new yq1(this.b, (byte[]) this.c.apply(wzVar.a));
        lcVar.l = null;
        ab1Var.b.execute(new ya1(ab1Var, h00Var2, lcVar.h(), (byte) 0));
    }
}
