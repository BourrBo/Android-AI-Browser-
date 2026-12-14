package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s31 extends dh4 {
    public final dh4 p;
    public final s01 q;
    public final long r;
    public final boolean s;
    public zd6 u;
    public boolean v;
    public g50 x;
    public dh4 y;
    public final long z;
    public final ei4 t = new ei4(0);
    public float w = 1.0f;

    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    public s31(dh4 dh4Var, dh4 dh4Var2, s01 s01Var, long j, boolean z, boolean z2) {
        this.p = dh4Var2;
        this.q = s01Var;
        this.r = j;
        this.s = z;
        this.y = dh4Var;
        long jH = dh4Var != null ? dh4Var.h() : 0L;
        long jH2 = dh4Var2 != null ? dh4Var2.h() : 0L;
        boolean z3 = jH != 9205357640488583168L;
        boolean z4 = jH2 != 9205357640488583168L;
        if (z2) {
            if (z4) {
                jH = jH2;
            } else if (!z3) {
                if (z3) {
                    jH = 9205357640488583168L;
                } else {
                    jH = 9205357640488583168L;
                }
            }
        } else if (z3 || !z4) {
            jH = 9205357640488583168L;
        } else {
            jH = (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH2 >> 32))))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jH & 4294967295L)), Float.intBitsToFloat((int) (jH2 & 4294967295L))))));
        }
        this.z = jH;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean a(float f) {
        this.w = f;
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean b(g50 g50Var) {
        this.x = g50Var;
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final long h() {
        return this.z;
    }

    @Override // com.aibrowser.runtime.dh4
    public final void i(k63 k63Var) {
        boolean z = this.v;
        dh4 dh4Var = this.p;
        if (z) {
            j(k63Var, dh4Var, this.w);
            return;
        }
        zd6 zd6Var = this.u;
        if (zd6Var == null) {
            zd6Var = new zd6(cr3.a());
            this.u = zd6Var;
        }
        float fD = un1.d(zd6.a(zd6Var.k)) / un1.d(this.r);
        float fN = et2.n(fD, 0.0f, 1.0f);
        float f = this.w;
        float f2 = fN * f;
        if (this.s) {
            f -= f2;
        }
        this.v = fD >= 1.0f;
        j(k63Var, this.y, f);
        j(k63Var, dh4Var, f2);
        if (this.v) {
            this.y = null;
        } else {
            ei4 ei4Var = this.t;
            ei4Var.h(ei4Var.g() + 1);
        }
    }

    public final void j(k63 k63Var, dh4 dh4Var, float f) {
        rl0 rl0Var = k63Var.k;
        if (dh4Var == null || f <= 0.0f) {
            return;
        }
        long jH = rl0Var.h();
        long jH2 = dh4Var.h();
        long jB = (jH2 == 9205357640488583168L || kt5.e(jH2) || jH == 9205357640488583168L || kt5.e(jH)) ? jH : ms7.b(jH2, this.q.c(jH2, jH));
        if (jH == 9205357640488583168L || kt5.e(jH)) {
            dh4Var.g(k63Var, jB, f, this.x);
            return;
        }
        long j = jB;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jH >> 32)) - Float.intBitsToFloat((int) (j >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jH & 4294967295L)) - Float.intBitsToFloat((int) (4294967295L & j))) / 2.0f;
        ((d45) rl0Var.l.l).l(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            dh4Var.g(k63Var, j, f, this.x);
        } finally {
            float f2 = -fIntBitsToFloat;
            float f3 = -fIntBitsToFloat2;
            ((d45) rl0Var.l.l).l(f2, f3, f2, f3);
        }
    }
}
