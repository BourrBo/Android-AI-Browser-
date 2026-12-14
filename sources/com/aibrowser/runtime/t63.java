package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t63 extends f63 {
    public final /* synthetic */ x63 b;
    public final /* synthetic */ o82 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t63(x63 x63Var, o82 o82Var, String str) {
        super(str);
        this.b = x63Var;
        this.c = o82Var;
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        x63 x63Var = this.b;
        q63 q63Var = x63Var.r;
        q63Var.k = cm3Var.getLayoutDirection();
        q63Var.l = cm3Var.a();
        q63Var.m = cm3Var.e0();
        boolean zI0 = cm3Var.i0();
        o82 o82Var = this.c;
        if (zI0 || x63Var.k.r == null) {
            x63Var.n = 0;
            bm3 bm3Var = (bm3) o82Var.invoke(q63Var, new tz0(j));
            return new s63(bm3Var, x63Var, x63Var.n, bm3Var);
        }
        x63Var.o = 0;
        bm3 bm3Var2 = (bm3) o82Var.invoke(x63Var.s, new tz0(j));
        return new r63(bm3Var2, x63Var, x63Var.o, bm3Var2);
    }
}
