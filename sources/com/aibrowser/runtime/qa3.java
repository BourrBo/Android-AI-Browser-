package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qa3 implements oa3 {
    public final pd1 a;
    public final /* synthetic */ nb3 b;
    public final /* synthetic */ boolean c;

    public qa3(nb3 nb3Var, boolean z) {
        this.b = nb3Var;
        this.c = z;
        this.a = zv5.b(new pa3(nb3Var, (byte) 0));
    }

    @Override // com.aibrowser.runtime.oa3
    public final int a() {
        nb3 nb3Var = this.b;
        return (int) (nb3Var.j().p == c74.k ? nb3Var.j().i() & 4294967295L : nb3Var.j().i() >> 32);
    }

    @Override // com.aibrowser.runtime.oa3
    public final float b() {
        nb3 nb3Var = this.b;
        return (nb3Var.h() * 500) + nb3Var.i();
    }

    @Override // com.aibrowser.runtime.oa3
    public final int c() {
        nb3 nb3Var = this.b;
        return (-nb3Var.j().m) + nb3Var.j().q;
    }

    @Override // com.aibrowser.runtime.oa3
    public final float d() {
        nb3 nb3Var = this.b;
        int iH = nb3Var.h();
        int i = nb3Var.i();
        return nb3Var.c() ? (iH * 500) + i + 100.0f : (iH * 500) + i;
    }

    @Override // com.aibrowser.runtime.oa3
    public final fs0 e() {
        boolean z = this.c;
        pd1 pd1Var = this.a;
        return z ? new fs0(((Number) pd1Var.getValue()).intValue(), 1) : new fs0(1, ((Number) pd1Var.getValue()).intValue());
    }

    @Override // com.aibrowser.runtime.oa3
    public final Object f(int i, ua3 ua3Var) {
        Object objL = nb3.l(this.b, i, ua3Var);
        return objL == e31.k ? objL : nm6.a;
    }
}
