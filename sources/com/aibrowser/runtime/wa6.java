package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wa6 extends kq3 implements ux0, z53 {
    public ua6 A;
    public final jc6 y;
    public uk6 z;

    public wa6(jc6 jc6Var) {
        this.y = jc6Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.hc1
    public final void V() {
        ua6 ua6Var = this.A;
        if (ua6Var != null) {
            ua6.a(ua6Var, t60.Q(this).J, null, null, 30);
        }
        ip2.y(this);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        jc6 jc6VarH = ip2.H(this.y, t60.Q(this).J);
        g42 g42Var = (g42) t60.s(this, ay0.k);
        e1(jc6VarH, g42Var);
        p53 p53Var = t60.Q(this).J;
        wc1 wc1Var = t60.Q(this).I;
        uk6 uk6Var = this.z;
        if (uk6Var != null) {
            this.A = new ua6(p53Var, wc1Var, g42Var, jc6VarH, uk6Var.k);
        } else {
            ul2.b("Font resolution state is not set.");
            lw.m();
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.z = null;
        this.A = null;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        ua6 ua6Var = this.A;
        if (ua6Var == null) {
            ul2.b("Min size state is not set.");
            lw.m();
            return null;
        }
        hi4 hi4Var = ua6Var.f;
        uk6 uk6Var = this.z;
        if (uk6Var == null) {
            ul2.b("Font resolution state is not set.");
            lw.m();
            return null;
        }
        Object obj = uk6Var.k;
        if (!qp2.o(obj, ua6Var.e)) {
            ua6Var.e = obj;
            hi4Var.setValue(Boolean.TRUE);
        }
        if (((Boolean) hi4Var.getValue()).booleanValue()) {
            ua6Var.g = g86.a(ua6Var.d, ua6Var.b, ua6Var.c);
            hi4Var.setValue(Boolean.FALSE);
        }
        long j2 = ua6Var.g;
        um4 um4VarF = vl3Var.F(uz0.e(j, uz0.b((int) (j2 >> 32), 0, (int) (j2 & 4294967295L), 0, 10)));
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 7));
    }

    public final void e1(jc6 jc6Var, g42 g42Var) {
        ww5 ww5Var = jc6Var.a;
        h42 h42Var = ww5Var.f;
        k52 k52Var = ww5Var.c;
        if (k52Var == null) {
            k52Var = k52.m;
        }
        i52 i52Var = ww5Var.d;
        int i = i52Var != null ? i52Var.a : 0;
        j52 j52Var = ww5Var.e;
        this.z = ((i42) g42Var).b(h42Var, k52Var, i, j52Var != null ? j52Var.a : 65535);
        ip2.y(this);
    }

    @Override // com.aibrowser.runtime.hc1, com.aibrowser.runtime.ep4
    public final void f() {
        ua6 ua6Var = this.A;
        if (ua6Var != null) {
            ua6.a(ua6Var, null, t60.Q(this).I, null, 29);
        }
        ip2.y(this);
    }
}
