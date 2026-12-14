package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fy6 implements nx0, ld3 {
    public final sd k;
    public final tx0 l;
    public boolean m;
    public rd3 n;
    public mv0 o = t60.u;

    public fy6(sd sdVar, tx0 tx0Var) {
        this.k = sdVar;
        this.l = tx0Var;
    }

    public final void a() {
        if (!this.m) {
            this.m = true;
            sd sdVar = this.k;
            sdVar.getView().setTag(R.id.wrapped_composition_tag, null);
            rd3 rd3Var = this.n;
            if (rd3Var != null) {
                rd3Var.f(this);
            }
            this.n = null;
            hj1 hj1Var = sdVar.q;
            if (hj1Var != null) {
                hj1Var.l.a();
            }
            sdVar.q = null;
        }
        this.l.m();
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        if (bd3Var == bd3.ON_DESTROY) {
            a();
        } else {
            if (bd3Var != bd3.ON_CREATE || this.m) {
                return;
            }
            c(this.o);
        }
    }

    public final void c(o82 o82Var) {
        this.k.setOnReadyForComposition(new i50(this, (mv0) o82Var, (byte) 24));
    }
}
