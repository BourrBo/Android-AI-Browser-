package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mw3 extends ix3 {
    public final kw0 f;
    public pv3 g;
    public final hi4 h;
    public final di4 i;
    public final ei4 j;

    public mw3(kw0 kw0Var) {
        super(new qv3((pv3) is0.O0((List) kw0Var.b().e.k.getValue())), true);
        this.f = kw0Var;
        this.h = ip2.A(Boolean.FALSE);
        this.i = new di4(0.0f);
        this.j = new ei4(2);
    }

    @Override // com.aibrowser.runtime.ix3
    public final void a() {
        this.h.setValue(Boolean.FALSE);
        this.i.h(0.0f);
        this.j.h(2);
        this.g = null;
    }

    @Override // com.aibrowser.runtime.ix3
    public final void b() {
        if (!g()) {
            j();
        }
        pv3 pv3Var = this.g;
        if (pv3Var != null) {
            this.f.e(pv3Var, false);
        }
        this.h.setValue(Boolean.FALSE);
        this.i.h(0.0f);
        this.j.h(2);
        this.g = null;
    }

    @Override // com.aibrowser.runtime.ix3
    public final void c(gx3 gx3Var) {
        this.h.setValue(Boolean.TRUE);
        this.i.h(gx3Var.b);
        this.j.h(gx3Var.a);
    }

    @Override // com.aibrowser.runtime.ix3
    public final void d(gx3 gx3Var) {
        j();
        this.h.setValue(Boolean.TRUE);
        this.i.h(gx3Var.b);
        this.j.h(gx3Var.a);
    }

    public final boolean g() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public final float h() {
        return this.i.g();
    }

    public final int i() {
        return this.j.g();
    }

    public final void j() {
        kw0 kw0Var = this.f;
        List list = (List) kw0Var.b().e.k.getValue();
        if (list.size() < 2) {
            return;
        }
        pv3 pv3Var = (pv3) is0.N0(list);
        pv3 pv3Var2 = (pv3) list.get(list.size() - 2);
        kw0Var.g(pv3Var);
        kw0Var.g(pv3Var2);
        this.g = pv3Var;
    }
}
