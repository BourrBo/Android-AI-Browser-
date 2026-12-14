package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yq3 extends g91 implements xq3 {
    public final ci3 m;
    public final y23 n;
    public final Map o;
    public final oe4 p;
    public ri1 q;
    public le4 r;
    public final boolean s;
    public final xh3 t;
    public final o36 u;

    public yq3(cv3 cv3Var, ci3 ci3Var, y23 y23Var, int i) {
        super(pm8.m, cv3Var);
        this.m = ci3Var;
        this.n = y23Var;
        if (!cv3Var.l) {
            zu3.v("Module name must be special: ", cv3Var);
            throw null;
        }
        this.o = mq1.k;
        oe4.a.getClass();
        oe4 oe4Var = (oe4) W(pm8.t);
        this.p = oe4Var == null ? ne4.b : oe4Var;
        this.s = true;
        this.t = ci3Var.b(new m(this, (byte) 23));
        this.u = new o36(new xv2(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.xq3
    public final rb3 N(c62 c62Var) {
        c62Var.getClass();
        s0();
        return (rb3) this.t.A(c62Var);
    }

    @Override // com.aibrowser.runtime.xq3
    public final Object W(wq3 wq3Var) {
        wq3Var.getClass();
        Object obj = this.o.get(wq3Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // com.aibrowser.runtime.xq3
    public final List c0() {
        if (this.q != null) {
            return lq1.k;
        }
        String str = getName().k;
        str.getClass();
        lw.x("Dependencies of module ", str, " were not set");
        return null;
    }

    @Override // com.aibrowser.runtime.xq3
    public final y23 f() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.xq3
    public final boolean g0(xq3 xq3Var) {
        xq3Var.getClass();
        if (this == xq3Var) {
            return true;
        }
        this.q.getClass();
        if (is0.y0(sq1.k, xq3Var)) {
            return true;
        }
        c0();
        return xq3Var.c0().contains(this);
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        return null;
    }

    @Override // com.aibrowser.runtime.xq3
    public final Collection s(c62 c62Var, k82 k82Var) {
        c62Var.getClass();
        s0();
        s0();
        return ((mx0) this.u.getValue()).s(c62Var, k82Var);
    }

    public final void s0() {
        if (this.s) {
            return;
        }
        if (W(fn7.a) != null) {
            zu3.c();
        } else {
            throw new tn1("Accessing invalid module descriptor " + this);
        }
    }

    @Override // com.aibrowser.runtime.g91
    public final String toString() {
        StringBuilder sb = new StringBuilder(g91.r0(this));
        if (!this.s) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        le4 le4Var = this.r;
        sb.append(le4Var != null ? le4Var.getClass().getSimpleName() : null);
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.o(this, obj);
    }
}
