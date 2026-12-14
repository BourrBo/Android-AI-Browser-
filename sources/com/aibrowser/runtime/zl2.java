package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zl2 extends ij3 {
    public zl2(am2 am2Var) {
        super(am2Var);
    }

    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        k0(j);
        qz3 qz3Var = this.E;
        nu3 nu3VarA = qz3Var.E.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            mj3 mj3Var = ((i63) objArr[i2]).Q.q;
            mj3Var.getClass();
            mj3Var.t = g63.m;
        }
        i63 i63Var = qz3Var.E;
        R0(i63Var.G.i(this, i63Var.l(), j));
        return this;
    }

    @Override // com.aibrowser.runtime.ij3
    public final void O0() {
        mj3 mj3Var = this.E.E.Q.q;
        mj3Var.getClass();
        mj3Var.N0();
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        gm2 gm2VarT = this.E.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.g(i63Var.P.d, i63Var.l(), i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        gm2 gm2VarT = this.E.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.d(i63Var.P.d, i63Var.l(), i);
    }

    @Override // com.aibrowser.runtime.gj3
    public final int p0(cb cbVar) {
        mj3 mj3Var = this.E.E.Q.q;
        mj3Var.getClass();
        cj3 cj3Var = mj3Var.B;
        if (!mj3Var.u) {
            m63 m63Var = mj3Var.p;
            if (m63Var.d == e63.l) {
                cj3Var.f = true;
                if (cj3Var.b) {
                    m63Var.f = true;
                    m63Var.g = true;
                }
            } else {
                cj3Var.g = true;
            }
        }
        zl2 zl2Var = mj3Var.i().m0;
        Boolean boolValueOf = zl2Var != null ? Boolean.valueOf(zl2Var.y) : null;
        zl2 zl2Var2 = mj3Var.i().m0;
        if (zl2Var2 != null) {
            zl2Var2.y = true;
        }
        mj3Var.N();
        zl2 zl2Var3 = mj3Var.i().m0;
        if (zl2Var3 != null) {
            zl2Var3.y = boolValueOf != null ? boolValueOf.booleanValue() : false;
        }
        Integer num = (Integer) cj3Var.i.get(cbVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.J.g(iIntValue, cbVar);
        return iIntValue;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        gm2 gm2VarT = this.E.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.c(i63Var.P.d, i63Var.l(), i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        gm2 gm2VarT = this.E.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.a(i63Var.P.d, i63Var.l(), i);
    }
}
