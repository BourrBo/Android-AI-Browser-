package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj3 implements o53 {
    public final ij3 k;

    public jj3(ij3 ij3Var) {
        this.k = ij3Var;
    }

    @Override // com.aibrowser.runtime.o53
    public final long D(long j) {
        return this.k.E.D(c34.f(j, b()));
    }

    @Override // com.aibrowser.runtime.o53
    public final long H(long j) {
        return c34.f(this.k.E.H(j), b());
    }

    @Override // com.aibrowser.runtime.o53
    public final o53 K() {
        ij3 ij3VarW0;
        if (!s()) {
            rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        qz3 qz3Var = this.k.E.E.P.d.G;
        if (qz3Var == null || (ij3VarW0 = qz3Var.W0()) == null) {
            return null;
        }
        return ij3VarW0.H;
    }

    @Override // com.aibrowser.runtime.o53
    public final long P(long j) {
        return c34.f(this.k.E.P(j), b());
    }

    @Override // com.aibrowser.runtime.o53
    public final void Q(o53 o53Var, float[] fArr) {
        this.k.E.Q(o53Var, fArr);
    }

    @Override // com.aibrowser.runtime.o53
    public final long R(long j) {
        return this.k.E.R(c34.f(j, b()));
    }

    @Override // com.aibrowser.runtime.o53
    public final long T(o53 o53Var, long j) {
        return f(o53Var, j);
    }

    public final qz3 a() {
        return this.k.E;
    }

    public final long b() {
        ij3 ij3Var = this.k;
        ij3 ij3VarA = gq8.a(ij3Var);
        return c34.e(f(ij3VarA.H, 0L), ij3Var.E.f(ij3VarA.E, 0L));
    }

    @Override // com.aibrowser.runtime.o53
    public final long e(long j) {
        return this.k.E.e(c34.f(j, b()));
    }

    @Override // com.aibrowser.runtime.o53
    public final long f(o53 o53Var, long j) {
        boolean z = o53Var instanceof jj3;
        ij3 ij3Var = this.k;
        if (!z) {
            ij3 ij3VarA = gq8.a(ij3Var);
            qz3 qz3Var = ij3VarA.E;
            long jF = f(ij3VarA.H, j);
            long j2 = ij3VarA.F;
            long jE = c34.e(jF, (4294967295L & ((long) Float.floatToRawIntBits((int) (j2 & 4294967295L)))) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32));
            if (!qz3Var.Y0().x) {
                rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            qz3Var.i1();
            qz3 qz3Var2 = qz3Var.G;
            if (qz3Var2 != null) {
                qz3Var = qz3Var2;
            }
            return c34.f(jE, qz3Var.f(o53Var, 0L));
        }
        ij3 ij3Var2 = ((jj3) o53Var).k;
        qz3 qz3Var3 = ij3Var2.E;
        qz3Var3.i1();
        ij3 ij3VarW0 = ij3Var.E.U0(qz3Var3).W0();
        if (ij3VarW0 != null) {
            long jB = vn2.b(vn2.c(ij3Var2.Q0(ij3VarW0, false), pj6.q0(j)), ij3Var.Q0(ij3VarW0, false));
            return (((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L);
        }
        ij3 ij3VarA2 = gq8.a(ij3Var2);
        long jC = vn2.c(vn2.c(ij3Var2.Q0(ij3VarA2, false), ij3VarA2.F), pj6.q0(j));
        ij3 ij3VarA3 = gq8.a(ij3Var);
        long jB2 = vn2.b(jC, vn2.c(ij3Var.Q0(ij3VarA3, false), ij3VarA3.F));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jB2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L;
        qz3 qz3Var4 = ij3VarA3.E.G;
        qz3Var4.getClass();
        qz3 qz3Var5 = ij3VarA2.E.G;
        qz3Var5.getClass();
        return qz3Var4.f(qz3Var5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // com.aibrowser.runtime.o53
    public final c15 g(o53 o53Var, boolean z) {
        return this.k.E.g(o53Var, z);
    }

    @Override // com.aibrowser.runtime.o53
    public final void l(float[] fArr) {
        this.k.E.l(fArr);
    }

    @Override // com.aibrowser.runtime.o53
    public final long p() {
        ij3 ij3Var = this.k;
        return (((long) ij3Var.k) << 32) | (((long) ij3Var.l) & 4294967295L);
    }

    @Override // com.aibrowser.runtime.o53
    public final boolean s() {
        return this.k.E.Y0().x;
    }
}
