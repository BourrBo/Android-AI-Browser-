package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vs {
    public final ct a;
    public final ct b;
    public final o32 c;
    public final d31 d;
    public rr e;
    public final hi4 f;
    public final hi4 g;
    public final hi4 h;

    public vs(ct ctVar, ct ctVar2, o32 o32Var, d31 d31Var, rr rrVar) {
        ctVar.getClass();
        ctVar2.getClass();
        o32Var.getClass();
        d31Var.getClass();
        this.a = ctVar;
        this.b = ctVar2;
        this.c = o32Var;
        this.d = d31Var;
        this.e = rrVar;
        Boolean bool = Boolean.FALSE;
        this.f = ip2.A(bool);
        this.g = ip2.A(bool);
        this.h = ip2.A(null);
    }

    public final boolean a() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final void b(hv hvVar, boolean z) {
        hvVar.getClass();
        if (!a() && z && (hvVar instanceof dv) && ((dv) hvVar).a) {
            c(true);
            this.a.a();
            this.b.a();
            qp2.U(this.d, null, g31.n, new w((byte) 13, (g11) null, (Object) this), 1);
        }
    }

    public final void c(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void d(hv hvVar) {
        hvVar.getClass();
        if (a()) {
            return;
        }
        if ((hvVar instanceof dv) || hvVar.equals(bv.a)) {
            c(true);
            qp2.U(this.d, null, g31.n, new us(this, hvVar, this.a.b(), this.b.b(), null), 1);
        }
    }
}
