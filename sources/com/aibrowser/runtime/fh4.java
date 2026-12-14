package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fh4 extends kq3 implements z53, ym1 {
    public bb A;
    public s01 B;
    public float C;
    public g50 D;
    public dh4 y;
    public boolean z;

    public static boolean f1(long j) {
        return !kt5.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean g1(long j) {
        return !kt5.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        if (!e1()) {
            return vl3Var.q(i);
        }
        long jH1 = h1(uz0.b(0, 0, 0, i, 7));
        return Math.max(tz0.j(jH1), vl3Var.q(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        if (!e1()) {
            return vl3Var.b(i);
        }
        long jH1 = h1(uz0.b(0, i, 0, 0, 13));
        return Math.max(tz0.i(jH1), vl3Var.b(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        if (!e1()) {
            return vl3Var.w(i);
        }
        long jH1 = h1(uz0.b(0, 0, 0, i, 7));
        return Math.max(tz0.j(jH1), vl3Var.w(i));
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(h1(j));
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new l0(um4VarF, (byte) 5));
    }

    public final boolean e1() {
        return this.z && this.y.h() != 9205357640488583168L;
    }

    public final long h1(long j) {
        boolean z = false;
        boolean z2 = tz0.d(j) && tz0.c(j);
        if (tz0.f(j) && tz0.e(j)) {
            z = true;
        }
        if ((!e1() && z2) || z) {
            return tz0.a(j, tz0.h(j), 0, tz0.g(j), 0, 10);
        }
        long jH = this.y.h();
        int iRound = g1(jH) ? Math.round(Float.intBitsToFloat((int) (jH >> 32))) : tz0.j(j);
        int iRound2 = f1(jH) ? Math.round(Float.intBitsToFloat((int) (jH & 4294967295L))) : tz0.i(j);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(uz0.f(j, iRound2))) & 4294967295L) | (((long) Float.floatToRawIntBits(uz0.g(j, iRound))) << 32);
        if (e1()) {
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(!g1(this.y.h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.y.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!f1(this.y.h()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.y.h() & 4294967295L)))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : ms7.b(jFloatToRawIntBits2, this.B.c(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return tz0.a(j, uz0.g(j, Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)))), 0, uz0.f(j, Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)))), 0, 10);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        long jH = this.y.h();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(g1(jH) ? Float.intBitsToFloat((int) (jH >> 32)) : Float.intBitsToFloat((int) (rl0Var.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f1(jH) ? Float.intBitsToFloat((int) (jH & 4294967295L)) : Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)))) & 4294967295L);
        long jB = (Float.intBitsToFloat((int) (rl0Var.h() >> 32)) == 0.0f || Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)) == 0.0f) ? 0L : ms7.b(jFloatToRawIntBits, this.B.c(jFloatToRawIntBits, rl0Var.h()));
        long jA = this.A.a((((long) Math.round(Float.intBitsToFloat((int) (jB >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L), (((long) Math.round(Float.intBitsToFloat((int) (rl0Var.h() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)))) & 4294967295L), k63Var.getLayoutDirection());
        float f = (int) (jA >> 32);
        float f2 = (int) (jA & 4294967295L);
        ((d45) rl0Var.l.l).v(f, f2);
        try {
            this.y.g(k63Var, jB, this.C, this.D);
            ((d45) rl0Var.l.l).v(-f, -f2);
            k63Var.b();
        } catch (Throwable th) {
            ((d45) rl0Var.l.l).v(-f, -f2);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        if (!e1()) {
            return vl3Var.V(i);
        }
        long jH1 = h1(uz0.b(0, i, 0, 0, 13));
        return Math.max(tz0.i(jH1), vl3Var.V(i));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.y + ", sizeToIntrinsics=" + this.z + ", alignment=" + this.A + ", alpha=" + this.C + ", colorFilter=" + this.D + ")";
    }
}
