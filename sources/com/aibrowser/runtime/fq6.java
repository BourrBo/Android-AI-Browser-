package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fq6 extends dh4 {
    public final hi4 p = ip2.A(new kt5(0));
    public final hi4 q = ip2.A(Boolean.FALSE);
    public final bq6 r;
    public final hi4 s;
    public float t;
    public g50 u;

    public fq6(ed2 ed2Var) {
        bq6 bq6Var = new bq6(ed2Var);
        bq6Var.f = new p73(this, (byte) 26);
        this.r = bq6Var;
        this.s = new hi4(nm6.a, lr0.H);
        this.t = 1.0f;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean a(float f) {
        this.t = f;
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean b(g50 g50Var) {
        this.u = g50Var;
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final long h() {
        return ((kt5) this.p.getValue()).a;
    }

    @Override // com.aibrowser.runtime.dh4
    public final void i(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        g50 g50Var = this.u;
        bq6 bq6Var = this.r;
        if (g50Var == null) {
            g50Var = (g50) bq6Var.g.getValue();
        }
        if (((Boolean) this.q.getValue()).booleanValue() && k63Var.getLayoutDirection() == p53.l) {
            long jC0 = rl0Var.C0();
            kr krVar = rl0Var.l;
            long jZ = krVar.z();
            krVar.v().e();
            try {
                ((d45) krVar.l).s(-1.0f, 1.0f, jC0);
                bq6Var.e(k63Var, this.t, g50Var);
                ps4.u(krVar, jZ);
            } catch (Throwable th) {
                ps4.u(krVar, jZ);
                throw th;
            }
        } else {
            bq6Var.e(k63Var, this.t, g50Var);
        }
        this.s.getValue();
    }
}
