package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class am2 extends qz3 {
    public static final zg n0;
    public final t46 l0;
    public zl2 m0;

    static {
        zg zgVarK = pj6.K();
        int i = ps0.h;
        zgVarK.g(ps0.d);
        zgVarK.m(1.0f);
        zgVarK.n(1);
        n0 = zgVarK;
    }

    public am2(i63 i63Var) {
        super(i63Var);
        t46 t46Var = new t46();
        t46Var.n = 0;
        this.l0 = t46Var;
        t46Var.r = this;
        this.m0 = i63Var.r != null ? new zl2(this) : null;
    }

    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        k0(j);
        i63 i63Var = this.E;
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((i63) objArr[i2]).Q.p.v = g63.m;
        }
        s1(i63Var.G.i(this, i63Var.m(), j));
        j1();
        return this;
    }

    @Override // com.aibrowser.runtime.qz3
    public final void T0() {
        if (this.m0 == null) {
            this.m0 = new zl2(this);
        }
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        gm2 gm2VarT = this.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.g(i63Var.P.d, i63Var.m(), i);
    }

    @Override // com.aibrowser.runtime.qz3
    public final ij3 W0() {
        return this.m0;
    }

    @Override // com.aibrowser.runtime.qz3
    public final kq3 Y0() {
        return this.l0;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        gm2 gm2VarT = this.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.d(i63Var.P.d, i63Var.m(), i);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.aibrowser.runtime.qz3
    public final void f1(pz3 pz3Var, long j, gf2 gf2Var, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        i63 i63Var;
        long jA;
        i63 i63Var2 = this.E;
        boolean z3 = false;
        if (pz3Var.d(i63Var2)) {
            if (!A1(j)) {
                i2 = i;
                if (i2 == 1 && (Float.floatToRawIntBits(Q0(j, X0())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = gf2Var.m;
                    nu3 nu3VarY = i63Var2.y();
                    objArr = nu3VarY.k;
                    i3 = nu3VarY.m - 1;
                    while (i3 >= 0) {
                        i63Var = (i63) objArr[i3];
                        if (i63Var.J()) {
                            pz3Var.e(i63Var, j, gf2Var, i2, z2);
                            jA = gf2Var.a();
                            if (ds3.N(jA) >= 0.0f && ds3.S(jA) && !ds3.R(jA) && !pz3Var.a(gf2Var, i63Var)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    gf2Var.m = i4;
                }
            }
            i2 = i;
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = gf2Var.m;
                nu3 nu3VarY2 = i63Var2.y();
                objArr = nu3VarY2.k;
                i3 = nu3VarY2.m - 1;
                while (i3 >= 0) {
                    i63Var = (i63) objArr[i3];
                    if (i63Var.J()) {
                        pz3Var.e(i63Var, j, gf2Var, i2, z2);
                        jA = gf2Var.a();
                        if (ds3.N(jA) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                gf2Var.m = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = gf2Var.m;
            nu3 nu3VarY3 = i63Var2.y();
            objArr = nu3VarY3.k;
            i3 = nu3VarY3.m - 1;
            while (i3 >= 0) {
                i63Var = (i63) objArr[i3];
                if (i63Var.J()) {
                    pz3Var.e(i63Var, j, gf2Var, i2, z2);
                    jA = gf2Var.a();
                    if (ds3.N(jA) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            gf2Var.m = i6;
        }
    }

    @Override // com.aibrowser.runtime.um4
    public final void h0(long j, float f, k82 k82Var) {
        p1(j, f, k82Var);
        if (this.x) {
            return;
        }
        this.E.Q.p.t0();
    }

    @Override // com.aibrowser.runtime.gj3
    public final int p0(cb cbVar) {
        zl2 zl2Var = this.m0;
        if (zl2Var != null) {
            return zl2Var.p0(cbVar);
        }
        zl3 zl3Var = this.E.Q.p;
        j63 j63Var = zl3Var.H;
        if (!zl3Var.w) {
            if (zl3Var.p.d == e63.k) {
                j63Var.f = true;
                if (j63Var.b) {
                    zl3Var.F = true;
                    zl3Var.G = true;
                }
            } else {
                j63Var.g = true;
            }
        }
        am2 am2VarI = zl3Var.i();
        boolean z = am2VarI.y;
        am2VarI.y = true;
        zl3Var.N();
        am2VarI.y = z;
        Integer num = (Integer) j63Var.i.get(cbVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        gm2 gm2VarT = this.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.c(i63Var.P.d, i63Var.m(), i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        gm2 gm2VarT = this.E.t();
        am3 am3VarC = gm2VarT.C();
        i63 i63Var = (i63) gm2VarT.k;
        return am3VarC.a(i63Var.P.d, i63Var.m(), i);
    }
}
