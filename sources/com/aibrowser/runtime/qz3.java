package com.aibrowser.runtime;

import android.graphics.Paint;
import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qz3 extends gj3 implements vl3, o53 {
    public static final tc3 e0 = new tc3((byte) 7);
    public static final tc3 f0 = new tc3((byte) 8);
    public static final p65 g0 = new p65();
    public static final l53 h0 = new l53();
    public static final float[] i0 = tl3.a();
    public static final oz3 j0 = new oz3();
    public static final es3 k0 = new es3((byte) 15, false);
    public final i63 E;
    public qz3 F;
    public qz3 G;
    public boolean H;
    public boolean I;
    public k82 J;
    public wc1 K;
    public p53 L;
    public bm3 N;
    public pt3 O;
    public float Q;
    public cu3 R;
    public l53 S;
    public c15 U;
    public c15 V;
    public boolean W;
    public boolean X;
    public sc2 Y;
    public pl0 Z;
    public k70 a0;
    public final lz3 b0;
    public boolean c0;
    public n84 d0;
    public float M = 0.8f;
    public long P = 0;
    public bq5 T = rl3.L;

    public qz3(i63 i63Var) {
        this.E = i63Var;
        this.K = i63Var.I;
        this.L = i63Var.J;
        c15 c15Var = c15.e;
        this.U = c15Var;
        this.V = c15Var;
        this.b0 = new lz3(this, (byte) 1);
    }

    public static qz3 u1(o53 o53Var) {
        qz3 qz3VarA;
        jj3 jj3Var = o53Var instanceof jj3 ? (jj3) o53Var : null;
        if (jj3Var != null && (qz3VarA = jj3Var.a()) != null) {
            return qz3VarA;
        }
        o53Var.getClass();
        return (qz3) o53Var;
    }

    @Override // com.aibrowser.runtime.gj3
    public final bm3 A0() {
        bm3 bm3Var = this.N;
        if (bm3Var != null) {
            return bm3Var;
        }
        lw.r("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x017d  */
    public final boolean A1(long j) {
        boolean z;
        boolean z2;
        boolean zD;
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        n84 n84Var = this.d0;
        if (n84Var == null || !this.I) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        sc2 sc2Var = ((vc2) n84Var).k;
        if (sc2Var.A) {
            qu2 qu2VarD = sc2Var.d();
            if (qu2VarD instanceof g74) {
                c15 c15Var = ((g74) qu2VarD).b;
                if (c15Var.a > fIntBitsToFloat || fIntBitsToFloat >= c15Var.c || c15Var.b > fIntBitsToFloat2 || fIntBitsToFloat2 >= c15Var.d) {
                    z = false;
                    z2 = true;
                }
                z = false;
                z2 = true;
            } else if (qu2VarD instanceof h74) {
                y95 y95Var = ((h74) qu2VarD).b;
                float f = y95Var.c;
                float f2 = y95Var.b;
                float f3 = y95Var.d;
                float f4 = y95Var.a;
                long j2 = y95Var.f;
                long j3 = y95Var.h;
                z = false;
                z2 = true;
                long j4 = y95Var.g;
                long j5 = y95Var.e;
                if (fIntBitsToFloat >= f4 && fIntBitsToFloat < f && fIntBitsToFloat2 >= f2 && fIntBitsToFloat2 < f3) {
                    int i = (int) (j5 >> 32);
                    float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                    int i2 = (int) (j2 >> 32);
                    if (Float.intBitsToFloat(i2) + fIntBitsToFloat3 <= f - f4) {
                        int i3 = (int) (j3 >> 32);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i3);
                        int i4 = (int) (j4 >> 32);
                        if (Float.intBitsToFloat(i4) + fIntBitsToFloat4 <= f - f4) {
                            int i5 = (int) (j5 & 4294967295L);
                            int i6 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= f3 - f2) {
                                int i7 = (int) (j2 & 4294967295L);
                                int i8 = (int) (j4 & 4294967295L);
                                if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= f3 - f2) {
                                    float fIntBitsToFloat5 = Float.intBitsToFloat(i) + f4;
                                    float fIntBitsToFloat6 = Float.intBitsToFloat(i5) + f2;
                                    float fIntBitsToFloat7 = f - Float.intBitsToFloat(i2);
                                    float fIntBitsToFloat8 = Float.intBitsToFloat(i7) + f2;
                                    float fIntBitsToFloat9 = f - Float.intBitsToFloat(i4);
                                    float fIntBitsToFloat10 = f3 - Float.intBitsToFloat(i8);
                                    float fIntBitsToFloat11 = f3 - Float.intBitsToFloat(i6);
                                    float fIntBitsToFloat12 = Float.intBitsToFloat(i3) + f4;
                                    if (fIntBitsToFloat < fIntBitsToFloat5 && fIntBitsToFloat2 < fIntBitsToFloat6) {
                                        zD = pu7.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat5, fIntBitsToFloat6, y95Var.e);
                                    } else if (fIntBitsToFloat < fIntBitsToFloat12 && fIntBitsToFloat2 > fIntBitsToFloat11) {
                                        zD = pu7.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat12, fIntBitsToFloat11, y95Var.h);
                                    } else if (fIntBitsToFloat <= fIntBitsToFloat7 || fIntBitsToFloat2 >= fIntBitsToFloat8) {
                                        zD = (fIntBitsToFloat <= fIntBitsToFloat9 || fIntBitsToFloat2 <= fIntBitsToFloat10) ? z2 : pu7.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat9, fIntBitsToFloat10, y95Var.g);
                                    } else {
                                        zD = pu7.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, y95Var.f);
                                    }
                                } else {
                                    gh ghVarA = ih.a();
                                    gh.c(ghVarA, y95Var);
                                    zD = pu7.c(fIntBitsToFloat, fIntBitsToFloat2, ghVarA);
                                }
                            } else {
                                gh ghVarA2 = ih.a();
                                gh.c(ghVarA2, y95Var);
                                zD = pu7.c(fIntBitsToFloat, fIntBitsToFloat2, ghVarA2);
                            }
                        } else {
                            gh ghVarA3 = ih.a();
                            gh.c(ghVarA3, y95Var);
                            zD = pu7.c(fIntBitsToFloat, fIntBitsToFloat2, ghVarA3);
                        }
                    } else {
                        gh ghVarA4 = ih.a();
                        gh.c(ghVarA4, y95Var);
                        zD = pu7.c(fIntBitsToFloat, fIntBitsToFloat2, ghVarA4);
                    }
                }
            } else {
                z = false;
                z2 = true;
                if (!(qu2VarD instanceof f74)) {
                    lw.q();
                    return false;
                }
                zD = pu7.c(fIntBitsToFloat, fIntBitsToFloat2, ((f74) qu2VarD).b);
            }
            zD = z;
        } else {
            z = false;
            z2 = true;
        }
        return zD ? z2 : z;
    }

    @Override // com.aibrowser.runtime.o53
    public final long D(long j) {
        if (!Y0().x) {
            rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((sd) l63.a(this.E)).q(R(j));
    }

    @Override // com.aibrowser.runtime.gj3
    public final gj3 D0() {
        return this.G;
    }

    @Override // com.aibrowser.runtime.gj3
    public final long E0() {
        return this.P;
    }

    @Override // com.aibrowser.runtime.o53
    public final long H(long j) {
        if (!Y0().x) {
            rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        o53 o53VarN = fo2.n(this);
        sd sdVar = (sd) l63.a(this.E);
        sdVar.A();
        return f(o53VarN, c34.e(tl3.b(j, sdVar.j0), o53VarN.R(0L)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // com.aibrowser.runtime.um4, com.aibrowser.runtime.vl3
    public final Object J() {
        i63 i63Var = this.E;
        if (!i63Var.P.c(64)) {
            return null;
        }
        Y0();
        Object objO0 = null;
        for (kq3 kq3Var = i63Var.P.e; kq3Var != null; kq3Var = kq3Var.o) {
            if ((kq3Var.m & 64) != 0) {
                ?? M = kq3Var;
                ?? nu3Var = 0;
                while (M != 0) {
                    if (M instanceof ii4) {
                        objO0 = ((ii4) M).O0(objO0);
                    } else if ((M.m & 64) != 0 && (M instanceof ic1)) {
                        kq3 kq3Var2 = ((ic1) M).z;
                        int i = 0;
                        M = M;
                        nu3Var = nu3Var;
                        while (kq3Var2 != null) {
                            if ((kq3Var2.m & 64) != 0) {
                                i++;
                                if (i == 1) {
                                    nu3Var = nu3Var;
                                    M = kq3Var2;
                                } else {
                                    if (nu3Var == 0) {
                                        nu3Var = new nu3(0, new kq3[16]);
                                    }
                                    if (M != 0) {
                                        nu3Var.b(M);
                                        M = 0;
                                    }
                                    nu3Var.b(kq3Var2);
                                }
                            }
                            kq3Var2 = kq3Var2.p;
                            M = M;
                            nu3Var = nu3Var;
                        }
                        if (i == 1) {
                        }
                    }
                    M = t60.M(nu3Var);
                }
            }
        }
        return objO0;
    }

    @Override // com.aibrowser.runtime.o53
    public final o53 K() {
        boolean z = Y0().x;
        i63 i63Var = this.E;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (i63 i63VarU = i63Var; i63VarU != null; i63VarU = i63VarU.u()) {
                sb.append("\n|");
                sb.append(i63VarU);
                sb.append(" isAttached=");
                sb.append(i63VarU.I());
                sb.append(" modifier=");
                sb.append(i63VarU.U);
                sb.append(" tail=");
                sb.append(Y0());
            }
            rl2.b(sb.toString());
        }
        i1();
        return i63Var.P.d.G;
    }

    @Override // com.aibrowser.runtime.gj3
    public final void L0() {
        h0(this.P, this.Q, this.J);
    }

    public final void N0(qz3 qz3Var, cu3 cu3Var, boolean z) {
        if (qz3Var == this) {
            return;
        }
        qz3 qz3Var2 = this.G;
        if (qz3Var2 != null) {
            qz3Var2.N0(qz3Var, cu3Var, z);
        }
        long j = this.P;
        float f = (int) (j >> 32);
        cu3Var.a -= f;
        cu3Var.c -= f;
        float f2 = (int) (j & 4294967295L);
        cu3Var.b -= f2;
        cu3Var.d -= f2;
        n84 n84Var = this.d0;
        if (n84Var != null) {
            vc2 vc2Var = (vc2) n84Var;
            float[] fArrA = vc2Var.a();
            if (!vc2Var.C) {
                if (fArrA == null) {
                    cu3Var.a = 0.0f;
                    cu3Var.b = 0.0f;
                    cu3Var.c = 0.0f;
                    cu3Var.d = 0.0f;
                } else {
                    tl3.c(fArrA, cu3Var);
                }
            }
            if (this.I && z) {
                long j2 = this.m;
                cu3Var.a(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long O0(qz3 qz3Var, long j) {
        if (qz3Var == this) {
            return j;
        }
        qz3 qz3Var2 = this.G;
        return (qz3Var2 == null || qp2.o(qz3Var, qz3Var2)) ? V0(j) : V0(qz3Var2.O0(qz3Var, j));
    }

    @Override // com.aibrowser.runtime.o53
    public final long P(long j) {
        if (!Y0().x) {
            rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return f(fo2.n(this), ((sd) l63.a(this.E)).F(j));
    }

    public final long P0(long j) {
        float fB0;
        float fA0;
        if (Z0()) {
            c15 c15Var = this.U;
            fB0 = c15Var.c - c15Var.a;
        } else {
            fB0 = b0();
        }
        if (Z0()) {
            c15 c15Var2 = this.U;
            fA0 = c15Var2.d - c15Var2.b;
        } else {
            fA0 = a0();
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - fB0;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - fA0;
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    @Override // com.aibrowser.runtime.o53
    public final void Q(o53 o53Var, float[] fArr) {
        qz3 qz3VarU1 = u1(o53Var);
        qz3VarU1.i1();
        qz3 qz3VarU0 = U0(qz3VarU1);
        tl3.d(fArr);
        qz3VarU1.x1(qz3VarU0, fArr);
        w1(qz3VarU0, fArr);
    }

    public final float Q0(long j, long j2) {
        if (b0() >= Float.intBitsToFloat((int) (j2 >> 32)) && a0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jP0 = P0(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jP0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jP0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - b0());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - a0()))) & 4294967295L);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) <= fIntBitsToFloat2) {
            return c34.d(jFloatToRawIntBits);
        }
        return Float.POSITIVE_INFINITY;
    }

    @Override // com.aibrowser.runtime.o53
    public final long R(long j) {
        if (!Y0().x) {
            rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        i1();
        while (this != null) {
            i63 i63Var = this.E;
            if (this == i63Var.P.d && !i63Var.m) {
                long jB = ((sd) l63.a(i63Var)).getRectManager().b(i63Var);
                if (!vn2.a(jB, 9223372034707292159L)) {
                    return pj6.p0(j, jB);
                }
            }
            n84 n84Var = this.d0;
            if (n84Var != null) {
                vc2 vc2Var = (vc2) n84Var;
                float[] fArrB = vc2Var.b();
                if (!vc2Var.C) {
                    j = tl3.b(j, fArrB);
                }
            }
            j = pj6.p0(j, this.P);
            this = this.G;
        }
        return j;
    }

    public final void R0(pl0 pl0Var, sc2 sc2Var) {
        n84 n84Var = this.d0;
        if (n84Var == null) {
            long j = this.P;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            pl0Var.n(f, f2);
            S0(pl0Var, sc2Var);
            pl0Var.n(-f, -f2);
            return;
        }
        vc2 vc2Var = (vc2) n84Var;
        rl0 rl0Var = vc2Var.w;
        vc2Var.g();
        vc2Var.D = vc2Var.k.a.p > 0.0f;
        kr krVar = rl0Var.l;
        krVar.G(pl0Var);
        krVar.m = sc2Var;
        qp2.H(rl0Var, vc2Var.k);
    }

    public final void S0(pl0 pl0Var, sc2 sc2Var) {
        qz3 qz3Var;
        pl0 pl0Var2;
        sc2 sc2Var2;
        kq3 kq3VarA1 = a1(4);
        if (kq3VarA1 == null) {
            o1(pl0Var, sc2Var);
            return;
        }
        i63 i63Var = this.E;
        i63Var.getClass();
        k63 sharedDrawScope = ((sd) l63.a(i63Var)).getSharedDrawScope();
        long jD = fo2.D(this.m);
        sharedDrawScope.getClass();
        nu3 nu3Var = null;
        while (kq3VarA1 != null) {
            if (kq3VarA1 instanceof ym1) {
                qz3Var = this;
                pl0Var2 = pl0Var;
                sc2Var2 = sc2Var;
                sharedDrawScope.c(pl0Var2, jD, qz3Var, (ym1) kq3VarA1, sc2Var2);
            } else {
                qz3Var = this;
                pl0Var2 = pl0Var;
                sc2Var2 = sc2Var;
                if ((kq3VarA1.m & 4) != 0 && (kq3VarA1 instanceof ic1)) {
                    int i = 0;
                    for (kq3 kq3Var = ((ic1) kq3VarA1).z; kq3Var != null; kq3Var = kq3Var.p) {
                        if ((kq3Var.m & 4) != 0) {
                            i++;
                            if (i == 1) {
                                kq3VarA1 = kq3Var;
                            } else {
                                if (nu3Var == null) {
                                    nu3Var = new nu3(0, new kq3[16]);
                                }
                                if (kq3VarA1 != null) {
                                    nu3Var.b(kq3VarA1);
                                    kq3VarA1 = null;
                                }
                                nu3Var.b(kq3Var);
                            }
                        }
                    }
                    if (i == 1) {
                    }
                }
                pl0Var = pl0Var2;
                this = qz3Var;
                sc2Var = sc2Var2;
            }
            kq3VarA1 = t60.M(nu3Var);
            pl0Var = pl0Var2;
            this = qz3Var;
            sc2Var = sc2Var2;
        }
    }

    @Override // com.aibrowser.runtime.o53
    public final long T(o53 o53Var, long j) {
        return f(o53Var, j);
    }

    public abstract void T0();

    public final qz3 U0(qz3 qz3Var) {
        i63 i63VarU = qz3Var.E;
        i63 i63Var = this.E;
        if (i63VarU == i63Var) {
            kq3 kq3VarY0 = qz3Var.Y0();
            kq3 kq3VarY1 = Y0();
            if (!kq3VarY1.k.x) {
                rl2.b("visitLocalAncestors called on an unattached node");
            }
            for (kq3 kq3Var = kq3VarY1.k.o; kq3Var != null; kq3Var = kq3Var.o) {
                if ((kq3Var.m & 2) != 0 && kq3Var == kq3VarY0) {
                    return qz3Var;
                }
            }
            return this;
        }
        while (i63VarU.z > i63Var.z) {
            i63VarU = i63VarU.u();
            i63VarU.getClass();
        }
        i63 i63VarU2 = i63Var;
        while (i63VarU2.z > i63VarU.z) {
            i63VarU2 = i63VarU2.u();
            i63VarU2.getClass();
        }
        while (i63VarU != i63VarU2) {
            i63VarU = i63VarU.u();
            i63VarU2 = i63VarU2.u();
            if (i63VarU == null || i63VarU2 == null) {
                lw.n("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (i63VarU2 != i63Var) {
            if (i63VarU != qz3Var.E) {
                return i63VarU.P.c;
            }
            return qz3Var;
        }
        return this;
    }

    public final long V0(long j) {
        long j2 = this.P;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        n84 n84Var = this.d0;
        if (n84Var != null) {
            vc2 vc2Var = (vc2) n84Var;
            float[] fArrA = vc2Var.a();
            if (fArrA == null) {
                return 9187343241974906880L;
            }
            if (!vc2Var.C) {
                return tl3.b(jFloatToRawIntBits, fArrA);
            }
        }
        return jFloatToRawIntBits;
    }

    public abstract ij3 W0();

    public final long X0() {
        return this.K.G0(this.E.K.d());
    }

    public abstract kq3 Y0();

    public final boolean Z0() {
        return this.W && !this.U.h();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.E.I.a();
    }

    public final kq3 a1(int i) {
        boolean zG = rz3.g(i);
        kq3 kq3VarY0 = Y0();
        if (!zG && (kq3VarY0 = kq3VarY0.o) == null) {
            return null;
        }
        for (kq3 kq3VarB1 = b1(zG); kq3VarB1 != null && (kq3VarB1.n & i) != 0; kq3VarB1 = kq3VarB1.p) {
            if ((kq3VarB1.m & i) != 0) {
                return kq3VarB1;
            }
            if (kq3VarB1 == kq3VarY0) {
                return null;
            }
        }
        return null;
    }

    public final kq3 b1(boolean z) {
        kq3 kq3VarY0;
        jz3 jz3Var = this.E.P;
        if (jz3Var.d == this) {
            return jz3Var.f;
        }
        qz3 qz3Var = this.G;
        if (!z) {
            if (qz3Var != null) {
                return qz3Var.Y0();
            }
            return null;
        }
        if (qz3Var == null || (kq3VarY0 = qz3Var.Y0()) == null) {
            return null;
        }
        return kq3VarY0.p;
    }

    public final void c1(kq3 kq3Var, pz3 pz3Var, long j, gf2 gf2Var, int i, boolean z) {
        if (kq3Var == null) {
            f1(pz3Var, j, gf2Var, i, z);
            return;
        }
        if (!pz3Var.f(kq3Var)) {
            c1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z);
            return;
        }
        int i2 = gf2Var.m;
        tt3 tt3Var = gf2Var.k;
        gf2Var.b(i2 + 1, tt3Var.b);
        gf2Var.m++;
        tt3Var.a(kq3Var);
        gf2Var.l.a(he.b(-1.0f, z, false));
        c1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z);
        gf2Var.m = i2;
    }

    public final void d1(kq3 kq3Var, pz3 pz3Var, long j, gf2 gf2Var, int i, boolean z, float f) {
        if (kq3Var == null) {
            f1(pz3Var, j, gf2Var, i, z);
            return;
        }
        if (!pz3Var.f(kq3Var)) {
            d1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z, f);
            return;
        }
        int i2 = gf2Var.m;
        tt3 tt3Var = gf2Var.k;
        gf2Var.b(i2 + 1, tt3Var.b);
        gf2Var.m++;
        tt3Var.a(kq3Var);
        gf2Var.l.a(he.b(f, z, false));
        n1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z, f, true);
        gf2Var.m = i2;
    }

    @Override // com.aibrowser.runtime.o53
    public final long e(long j) {
        long jR = R(j);
        sd sdVar = (sd) l63.a(this.E);
        sdVar.A();
        return tl3.b(jR, sdVar.i0);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.E.I.e0();
    }

    public final void e1(pz3 pz3Var, long j, gf2 gf2Var, int i, boolean z) {
        boolean z2;
        tt3 tt3Var = gf2Var.k;
        kq3 kq3VarA1 = a1(pz3Var.b());
        boolean z3 = false;
        if (!A1(j)) {
            if (i == 1) {
                float fQ0 = Q0(j, X0());
                if ((Float.floatToRawIntBits(fQ0) & Integer.MAX_VALUE) < 2139095040) {
                    if (gf2Var.m != tt3Var.b - 1) {
                        if (ds3.I(gf2Var.a(), he.b(fQ0, false, false)) <= 0) {
                            return;
                        }
                    }
                    d1(kq3VarA1, pz3Var, j, gf2Var, i, false, fQ0);
                    return;
                }
                return;
            }
            return;
        }
        if (kq3VarA1 == null) {
            f1(pz3Var, j, gf2Var, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < b0() && fIntBitsToFloat2 < a0()) {
            c1(kq3VarA1, pz3Var, j, gf2Var, i, z);
            return;
        }
        float fQ1 = i == 1 ? Q0(j, X0()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fQ1) & Integer.MAX_VALUE) < 2139095040) {
            if (gf2Var.m == tt3Var.b - 1) {
                z2 = z;
            } else {
                z2 = z;
                if (ds3.I(gf2Var.a(), he.b(fQ1, z2, false)) > 0) {
                }
            }
            z3 = true;
        } else {
            z2 = z;
        }
        n1(kq3VarA1, pz3Var, j, gf2Var, i, z2, fQ1, z3);
    }

    @Override // com.aibrowser.runtime.o53
    public final long f(o53 o53Var, long j) {
        if (o53Var instanceof jj3) {
            jj3 jj3Var = (jj3) o53Var;
            jj3Var.a().i1();
            return jj3Var.f(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        qz3 qz3VarU1 = u1(o53Var);
        qz3VarU1.i1();
        qz3 qz3VarU0 = U0(qz3VarU1);
        while (qz3VarU1 != qz3VarU0) {
            n84 n84Var = qz3VarU1.d0;
            if (n84Var != null) {
                vc2 vc2Var = (vc2) n84Var;
                float[] fArrB = vc2Var.b();
                if (!vc2Var.C) {
                    j = tl3.b(j, fArrB);
                }
            }
            j = pj6.p0(j, qz3VarU1.P);
            qz3VarU1 = qz3VarU1.G;
            qz3VarU1.getClass();
        }
        return O0(qz3VarU0, j);
    }

    public void f1(pz3 pz3Var, long j, gf2 gf2Var, int i, boolean z) {
        qz3 qz3Var = this.F;
        if (qz3Var != null) {
            qz3Var.e1(pz3Var, qz3Var.V0(j), gf2Var, i, z);
        }
    }

    @Override // com.aibrowser.runtime.o53
    public final c15 g(o53 o53Var, boolean z) {
        if (!Y0().x) {
            rl2.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!o53Var.s()) {
            rl2.b("LayoutCoordinates " + o53Var + " is not attached!");
        }
        qz3 qz3VarU1 = u1(o53Var);
        qz3VarU1.i1();
        qz3 qz3VarU0 = U0(qz3VarU1);
        cu3 cu3Var = this.R;
        if (cu3Var == null) {
            cu3Var = new cu3();
            this.R = cu3Var;
        }
        cu3Var.a = 0.0f;
        cu3Var.b = 0.0f;
        cu3Var.c = (int) (o53Var.p() >> 32);
        cu3Var.d = (int) (o53Var.p() & 4294967295L);
        while (qz3VarU1 != qz3VarU0) {
            qz3VarU1.q1(cu3Var, z, false);
            if (cu3Var.b()) {
                return c15.e;
            }
            qz3VarU1 = qz3VarU1.G;
            qz3VarU1.getClass();
        }
        N0(qz3VarU0, cu3Var, z);
        return new c15(cu3Var.a, cu3Var.b, cu3Var.c, cu3Var.d);
    }

    public final void g1() {
        n84 n84Var = this.d0;
        if (n84Var != null) {
            ((vc2) n84Var).c();
            return;
        }
        qz3 qz3Var = this.G;
        if (qz3Var != null) {
            qz3Var.g1();
        }
    }

    @Override // com.aibrowser.runtime.jp2
    public final p53 getLayoutDirection() {
        return this.E.J;
    }

    public final boolean h1() {
        if (this.d0 != null && this.M <= 0.0f) {
            return true;
        }
        qz3 qz3Var = this.G;
        if (qz3Var != null) {
            return qz3Var.h1();
        }
        return false;
    }

    public final void i1() {
        this.E.Q.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void j1() {
        kq3 kq3VarY0;
        boolean zG = rz3.g(128);
        kq3 kq3VarB1 = b1(zG);
        if (kq3VarB1 == null || (kq3VarB1.k.n & 128) == 0) {
            return;
        }
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            if (!zG) {
                kq3VarY0 = Y0().o;
                if (kq3VarY0 == null) {
                }
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
            }
            kq3VarY0 = Y0();
            for (kq3 kq3VarB2 = b1(zG); kq3VarB2 != null && (kq3VarB2.n & 128) != 0; kq3VarB2 = kq3VarB2.p) {
                if ((kq3VarB2.m & 128) != 0) {
                    ?? M = kq3VarB2;
                    ?? nu3Var = 0;
                    while (M != 0) {
                        if (M instanceof dm3) {
                            ((dm3) M).b(this.m);
                        } else if ((M.m & 128) != 0 && (M instanceof ic1)) {
                            kq3 kq3Var = ((ic1) M).z;
                            int i = 0;
                            M = M;
                            nu3Var = nu3Var;
                            while (kq3Var != null) {
                                if ((kq3Var.m & 128) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nu3Var = nu3Var;
                                        M = kq3Var;
                                    } else {
                                        if (nu3Var == 0) {
                                            nu3Var = new nu3(0, new kq3[16]);
                                        }
                                        if (M != 0) {
                                            nu3Var.b(M);
                                            M = 0;
                                        }
                                        nu3Var.b(kq3Var);
                                    }
                                }
                                kq3Var = kq3Var.p;
                                M = M;
                                nu3Var = nu3Var;
                            }
                            if (i == 1) {
                            }
                        }
                        M = t60.M(nu3Var);
                    }
                }
                if (kq3VarB2 == kq3VarY0) {
                    break;
                }
            }
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void k1() {
        boolean zG = rz3.g(4194304);
        kq3 kq3VarY0 = Y0();
        if (!zG && (kq3VarY0 = kq3VarY0.o) == null) {
            return;
        }
        for (kq3 kq3VarB1 = b1(zG); kq3VarB1 != null && (kq3VarB1.n & 4194304) != 0; kq3VarB1 = kq3VarB1.p) {
            if ((kq3VarB1.m & 4194304) != 0) {
                ?? M = kq3VarB1;
                ?? nu3Var = 0;
                while (M != 0) {
                    if (M instanceof m53) {
                        ((m53) M).j0(this);
                    } else if ((M.m & 4194304) != 0 && (M instanceof ic1)) {
                        kq3 kq3Var = ((ic1) M).z;
                        int i = 0;
                        M = M;
                        nu3Var = nu3Var;
                        while (kq3Var != null) {
                            if ((kq3Var.m & 4194304) != 0) {
                                i++;
                                if (i == 1) {
                                    nu3Var = nu3Var;
                                    M = kq3Var;
                                } else {
                                    if (nu3Var == 0) {
                                        nu3Var = new nu3(0, new kq3[16]);
                                    }
                                    if (M != 0) {
                                        nu3Var.b(M);
                                        M = 0;
                                    }
                                    nu3Var.b(kq3Var);
                                }
                            }
                            kq3Var = kq3Var.p;
                            M = M;
                            nu3Var = nu3Var;
                        }
                        if (i == 1) {
                        }
                    }
                    M = t60.M(nu3Var);
                }
            }
            if (kq3VarB1 == kq3VarY0) {
                return;
            }
        }
    }

    @Override // com.aibrowser.runtime.o53
    public final void l(float[] fArr) {
        q84 q84VarA = l63.a(this.E);
        qz3 qz3VarU1 = u1(fo2.n(this));
        x1(qz3VarU1, fArr);
        if (q84VarA instanceof sd) {
            ((sd) q84VarA).p(fArr);
            return;
        }
        long jD = qz3VarU1.D(0L);
        if ((9223372034707292159L & jD) != 9205357640488583168L) {
            tl3.f(fArr, Float.intBitsToFloat((int) (jD >> 32)), Float.intBitsToFloat((int) (jD & 4294967295L)));
        }
    }

    public final void l1() {
        this.H = true;
        this.b0.a();
        r1();
        if (vn2.a(this.P, 0L)) {
            return;
        }
        this.E.O(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void m1() {
        boolean zG = rz3.g(1048576);
        kq3 kq3VarB1 = b1(zG);
        if (kq3VarB1 == null || (kq3VarB1.k.n & 1048576) == 0) {
            return;
        }
        kq3 kq3VarY0 = Y0();
        if (!zG && (kq3VarY0 = kq3VarY0.o) == null) {
            return;
        }
        for (kq3 kq3VarB2 = b1(zG); kq3VarB2 != null && (kq3VarB2.n & 1048576) != 0; kq3VarB2 = kq3VarB2.p) {
            if ((kq3VarB2.m & 1048576) != 0) {
                ?? M = kq3VarB2;
                ?? nu3Var = 0;
                while (M != 0) {
                    if (M instanceof xm6) {
                        ((xm6) M).R0();
                    } else if ((M.m & 1048576) != 0 && (M instanceof ic1)) {
                        kq3 kq3Var = ((ic1) M).z;
                        int i = 0;
                        M = M;
                        nu3Var = nu3Var;
                        while (kq3Var != null) {
                            if ((kq3Var.m & 1048576) != 0) {
                                i++;
                                if (i == 1) {
                                    nu3Var = nu3Var;
                                    M = kq3Var;
                                } else {
                                    if (nu3Var == 0) {
                                        nu3Var = new nu3(0, new kq3[16]);
                                    }
                                    if (M != 0) {
                                        nu3Var.b(M);
                                        M = 0;
                                    }
                                    nu3Var.b(kq3Var);
                                }
                            }
                            kq3Var = kq3Var.p;
                            M = M;
                            nu3Var = nu3Var;
                        }
                        if (i == 1) {
                        }
                    }
                    M = t60.M(nu3Var);
                }
            }
            if (kq3VarB2 == kq3VarY0) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0180 A[PHI: r3
  0x0180: PHI (r3v16 ??) = (r3v1 ??), (r3v1 ??), (r3v18 ??) binds: [B:43:0x014b, B:45:0x014f, B:59:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r4v13 */
    public final void n1(final kq3 kq3Var, final pz3 pz3Var, final long j, final gf2 gf2Var, int i, final boolean z, final float f, final boolean z2) {
        ?? M;
        tt3 tt3Var = gf2Var.k;
        if (kq3Var == null) {
            f1(pz3Var, j, gf2Var, i, z);
            return;
        }
        if (!pz3Var.f(kq3Var)) {
            n1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z, f, z2);
            return;
        }
        int i2 = i;
        if (i2 == 3 || i2 == 4) {
            ?? r2 = kq3Var;
            ?? nu3Var = 0;
            while (r2 != 0) {
                if (r2 instanceof ep4) {
                    long jS = ((ep4) r2).s();
                    int i3 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i3);
                    i63 i63Var = this.E;
                    if (fIntBitsToFloat < (-jf6.a(jS, i63Var.J))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i3) >= jf6.b(jS, i63Var.J) + b0()) {
                        break;
                    }
                    int i4 = (int) (j & 4294967295L);
                    if (Float.intBitsToFloat(i4) < (-jf6.d(jS))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= jf6.c(jS) + a0()) {
                        break;
                    }
                    final int i5 = i2;
                    z72 z72Var = new z72() { // from class: com.aibrowser.runtime.mz3
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            pz3 pz3Var2 = pz3Var;
                            this.k.n1(hw2.u(kq3Var, pz3Var2.b()), pz3Var2, j, gf2Var, i5, z, f, z2);
                            return nm6.a;
                        }
                    };
                    kt3 kt3Var = gf2Var.l;
                    int i6 = gf2Var.m;
                    int i7 = tt3Var.b;
                    if (i6 == i7 - 1) {
                        gf2Var.b(i6 + 1, i7);
                        gf2Var.m++;
                        tt3Var.a(kq3Var);
                        kt3Var.a(he.b(0.0f, z, true));
                        z72Var.a();
                        gf2Var.m = i6;
                        return;
                    }
                    long jA = gf2Var.a();
                    int i8 = gf2Var.m;
                    if (!ds3.R(jA)) {
                        if (ds3.N(jA) > 0.0f) {
                            int i9 = gf2Var.m;
                            gf2Var.b(i9 + 1, tt3Var.b);
                            gf2Var.m++;
                            tt3Var.a(kq3Var);
                            kt3Var.a(he.b(0.0f, z, true));
                            z72Var.a();
                            gf2Var.m = i9;
                            return;
                        }
                        return;
                    }
                    int i10 = tt3Var.b;
                    int i11 = i10 - 1;
                    gf2Var.m = i11;
                    gf2Var.b(i10, tt3Var.b);
                    gf2Var.m++;
                    tt3Var.a(kq3Var);
                    kt3Var.a(he.b(0.0f, z, true));
                    z72Var.a();
                    gf2Var.m = i11;
                    if (ds3.N(gf2Var.a()) < 0.0f) {
                        gf2Var.b(i8 + 1, gf2Var.m + 1);
                    }
                    gf2Var.m = i8;
                    return;
                }
                if ((r2.m & 16) == 0 || !(r2 instanceof ic1)) {
                    M = r2;
                    nu3Var = nu3Var;
                    M = t60.M(nu3Var);
                } else {
                    kq3 kq3Var2 = ((ic1) r2).z;
                    int i12 = 0;
                    while (kq3Var2 != null) {
                        if ((kq3Var2.m & 16) != 0) {
                            i12++;
                            if (i12 == 1) {
                                M = r2;
                                nu3Var = nu3Var;
                                nu3Var = nu3Var;
                                M = kq3Var2;
                            } else {
                                if (nu3Var == 0) {
                                    nu3Var = new nu3(0, new kq3[16]);
                                }
                                if (M != 0) {
                                    nu3Var.b(M);
                                    M = 0;
                                }
                                nu3Var.b(kq3Var2);
                            }
                        } else {
                            M = r2;
                            nu3Var = nu3Var;
                        }
                        kq3Var2 = kq3Var2.p;
                        M = M;
                        nu3Var = nu3Var;
                    }
                    if (i12 == 1) {
                        M = r2;
                        nu3Var = nu3Var;
                    } else {
                        M = r2;
                        nu3Var = nu3Var;
                        M = t60.M(nu3Var);
                    }
                }
                i2 = i;
                r2 = M;
                nu3Var = nu3Var;
            }
        }
        if (z2) {
            d1(kq3Var, pz3Var, j, gf2Var, i, z, f);
        } else {
            t1(kq3Var, pz3Var, j, gf2Var, i, z, f);
        }
    }

    public void o1(pl0 pl0Var, sc2 sc2Var) {
        i63 i63Var = this.E;
        q84 q84VarA = l63.a(i63Var);
        nu3 nu3VarY = i63Var.y();
        Object[] objArr = nu3VarY.k;
        int i = nu3VarY.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            if (i63Var2.J()) {
                i63Var2.i(pl0Var, sc2Var);
            }
        }
        if (((sd) q84VarA).getShowLayoutBounds()) {
            zg zgVar = am2.n0;
            long j = this.m;
            pl0Var.i(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, zgVar);
        }
    }

    @Override // com.aibrowser.runtime.o53
    public final long p() {
        return this.m;
    }

    public final void p1(long j, float f, k82 k82Var) {
        y1(k82Var, false);
        boolean zA = vn2.a(this.P, j);
        i63 i63Var = this.E;
        if (!zA) {
            ((sd) l63.a(i63Var)).L(-4.0f);
            this.P = j;
            n84 n84Var = this.d0;
            if (n84Var != null) {
                ((vc2) n84Var).d(j);
            } else {
                qz3 qz3Var = this.G;
                if (qz3Var != null) {
                    qz3Var.g1();
                }
            }
            i63Var.O(this);
            gj3.H0(this);
            q84 q84Var = i63Var.x;
            if (q84Var != null) {
                ((sd) q84Var).v(i63Var);
            }
        }
        this.Q = f;
        if (this == i63Var.P.d && !this.y) {
            ((sd) l63.a(i63Var)).getRectManager().g(i63Var);
        }
        if (this.y) {
            return;
        }
        s0(A0());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    public final void q1(cu3 cu3Var, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        n84 n84Var = this.d0;
        if (n84Var != null) {
            if (this.I) {
                if (z2) {
                    long jX0 = X0();
                    float f = cu3Var.a;
                    float f2 = cu3Var.b;
                    if (cu3Var.c >= 0.0f) {
                        long j = this.m;
                        if (f > ((int) (j >> 32)) || cu3Var.d < 0.0f || f2 > ((int) (j & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jX0 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jX0 & 4294967295L));
                            float f3 = (fIntBitsToFloat - (cu3Var.c - cu3Var.a)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (cu3Var.d - cu3Var.b)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j2 = this.m;
                    float f7 = (int) (j2 >> 32);
                    int i = (int) (jX0 >> 32);
                    float f8 = (int) (j2 & 4294967295L);
                    int i2 = (int) (jX0 & 4294967295L);
                    cu3Var.a(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j3 = this.m;
                    cu3Var.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (cu3Var.b()) {
                    return;
                }
            }
            vc2 vc2Var = (vc2) n84Var;
            float[] fArrB = vc2Var.b();
            if (!vc2Var.C) {
                if (fArrB == null) {
                    cu3Var.a = 0.0f;
                    cu3Var.b = 0.0f;
                    cu3Var.c = 0.0f;
                    cu3Var.d = 0.0f;
                } else {
                    tl3.c(fArrB, cu3Var);
                }
            }
        }
        long j4 = this.P;
        float f9 = (int) (j4 >> 32);
        cu3Var.a += f9;
        cu3Var.c += f9;
        float f10 = (int) (j4 & 4294967295L);
        cu3Var.b += f10;
        cu3Var.d += f10;
    }

    public final void r1() {
        if (this.d0 != null) {
            y1(null, false);
            this.E.V(false);
        }
    }

    @Override // com.aibrowser.runtime.o53
    public final boolean s() {
        return Y0().x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [com.aibrowser.runtime.nu3] */
    public final void s1(bm3 bm3Var) {
        qz3 qz3Var;
        bm3 bm3Var2 = this.N;
        if (bm3Var != bm3Var2) {
            this.N = bm3Var;
            i63 i63Var = this.E;
            int i = 0;
            if (bm3Var2 == null || bm3Var.b() != bm3Var2.b() || bm3Var.a() != bm3Var2.a()) {
                int iB = bm3Var.b();
                int iA = bm3Var.a();
                n84 n84Var = this.d0;
                if (n84Var != null) {
                    ((vc2) n84Var).e((((long) iB) << 32) | (((long) iA) & 4294967295L));
                } else if (i63Var.J() && (qz3Var = this.G) != null) {
                    qz3Var.g1();
                }
                j0((((long) iA) & 4294967295L) | (((long) iB) << 32));
                if (this.J != null) {
                    z1(false);
                }
                boolean zG = rz3.g(4);
                kq3 kq3VarY0 = Y0();
                if (zG || (kq3VarY0 = kq3VarY0.o) != null) {
                    for (kq3 kq3VarB1 = b1(zG); kq3VarB1 != null && (kq3VarB1.n & 4) != 0; kq3VarB1 = kq3VarB1.p) {
                        if ((kq3VarB1.m & 4) != 0) {
                            ?? M = kq3VarB1;
                            ?? nu3Var = 0;
                            while (M != 0) {
                                if (M instanceof ym1) {
                                    ((ym1) M).N();
                                } else if ((M.m & 4) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var = ((ic1) M).z;
                                    int i2 = 0;
                                    M = M;
                                    nu3Var = nu3Var;
                                    while (kq3Var != null) {
                                        if ((kq3Var.m & 4) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nu3Var = nu3Var;
                                                M = kq3Var;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var);
                                            }
                                        }
                                        kq3Var = kq3Var.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                        if (kq3VarB1 == kq3VarY0) {
                            break;
                        }
                    }
                }
                q84 q84Var = i63Var.x;
                if (q84Var != null) {
                    ((sd) q84Var).v(i63Var);
                }
                i63Var.O(this);
            }
            pt3 pt3Var = this.O;
            if ((pt3Var == null || pt3Var.e == 0) && bm3Var.c().isEmpty()) {
                return;
            }
            pt3 pt3Var2 = this.O;
            Map mapC = bm3Var.c();
            if (pt3Var2 != null && pt3Var2.e == mapC.size()) {
                Object[] objArr = pt3Var2.b;
                int[] iArr = pt3Var2.c;
                long[] jArr = pt3Var2.a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mapC.get((cb) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            i63Var.Q.p.H.g();
            pt3 pt3Var3 = this.O;
            if (pt3Var3 == null) {
                pt3 pt3Var4 = u14.a;
                pt3Var3 = new pt3();
                this.O = pt3Var3;
            }
            pt3Var3.a();
            for (Map.Entry entry : bm3Var.c().entrySet()) {
                pt3Var3.g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // com.aibrowser.runtime.gj3
    public final gj3 t0() {
        return this.F;
    }

    public final void t1(final kq3 kq3Var, final pz3 pz3Var, final long j, final gf2 gf2Var, final int i, final boolean z, final float f) {
        int i2;
        tt3 tt3Var = gf2Var.k;
        if (kq3Var == null) {
            f1(pz3Var, j, gf2Var, i, z);
            return;
        }
        if (!pz3Var.f(kq3Var)) {
            t1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z, f);
            return;
        }
        if (!pz3Var.h(kq3Var)) {
            n1(hw2.u(kq3Var, pz3Var.b()), pz3Var, j, gf2Var, i, z, f, false);
            return;
        }
        z72 z72Var = new z72() { // from class: com.aibrowser.runtime.nz3
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                pz3 pz3Var2 = pz3Var;
                this.k.n1(hw2.u(kq3Var, pz3Var2.b()), pz3Var2, j, gf2Var, i, z, f, false);
                return nm6.a;
            }
        };
        kt3 kt3Var = gf2Var.l;
        int i3 = gf2Var.m;
        int i4 = tt3Var.b;
        if (i3 != i4 - 1) {
            long jA = gf2Var.a();
            int i5 = gf2Var.m;
            int i6 = tt3Var.b;
            int i7 = i6 - 1;
            gf2Var.m = i7;
            gf2Var.b(i6, tt3Var.b);
            gf2Var.m++;
            tt3Var.a(kq3Var);
            kt3Var.a(he.b(f, z, false));
            z72Var.a();
            gf2Var.m = i7;
            long jA2 = gf2Var.a();
            if (gf2Var.m + 1 >= tt3Var.b - 1 || ds3.I(jA, jA2) <= 0) {
                gf2Var.b(gf2Var.m + 1, tt3Var.b);
            } else {
                int i8 = i5 + 1;
                boolean zR = ds3.R(jA2);
                int i9 = gf2Var.m;
                gf2Var.b(i8, zR ? i9 + 2 : i9 + 1);
            }
            gf2Var.m = i5;
            return;
        }
        int i10 = i3 + 1;
        gf2Var.b(i10, i4);
        gf2Var.m++;
        tt3Var.a(kq3Var);
        kt3Var.a(he.b(f, z, false));
        z72Var.a();
        gf2Var.m = i3;
        if (i10 == tt3Var.b - 1 || ds3.R(gf2Var.a())) {
            int i11 = gf2Var.m;
            int i12 = i11 + 1;
            tt3Var.l(i12);
            if (i12 < 0 || i12 >= (i2 = kt3Var.b)) {
                yn7.g("Index must be between 0 and size");
                throw null;
            }
            long[] jArr = kt3Var.a;
            long j2 = jArr[i12];
            if (i12 != i2 - 1) {
                ix.x0(jArr, jArr, i12, i11 + 2, i2);
            }
            kt3Var.b--;
        }
    }

    public final c15 v1() {
        if (Y0().x) {
            o53 o53VarN = fo2.n(this);
            cu3 cu3Var = this.R;
            if (cu3Var == null) {
                cu3Var = new cu3();
                this.R = cu3Var;
            }
            long jP0 = P0(X0());
            float f = Z0() ? this.U.a : 0.0f;
            float f2 = Z0() ? this.U.b : 0.0f;
            float fB0 = Z0() ? this.U.c : b0();
            float fA0 = Z0() ? this.U.d : a0();
            int i = (int) (jP0 >> 32);
            cu3Var.a = f - Float.intBitsToFloat(i);
            int i2 = (int) (jP0 & 4294967295L);
            cu3Var.b = f2 - Float.intBitsToFloat(i2);
            cu3Var.c = Float.intBitsToFloat(i) + fB0;
            cu3Var.d = Float.intBitsToFloat(i2) + fA0;
            while (this != o53VarN) {
                this.q1(cu3Var, false, true);
                if (!cu3Var.b()) {
                    this = this.G;
                    this.getClass();
                }
            }
            return new c15(cu3Var.a, cu3Var.b, cu3Var.c, cu3Var.d);
        }
        return c15.e;
    }

    public final void w1(qz3 qz3Var, float[] fArr) {
        float[] fArrA;
        if (qp2.o(qz3Var, this)) {
            return;
        }
        qz3 qz3Var2 = this.G;
        qz3Var2.getClass();
        qz3Var2.w1(qz3Var, fArr);
        if (!vn2.a(this.P, 0L)) {
            float[] fArr2 = i0;
            tl3.d(fArr2);
            long j = this.P;
            tl3.f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            tl3.e(fArr, fArr2);
        }
        n84 n84Var = this.d0;
        if (n84Var == null || (fArrA = ((vc2) n84Var).a()) == null) {
            return;
        }
        tl3.e(fArr, fArrA);
    }

    public final void x1(qz3 qz3Var, float[] fArr) {
        while (!this.equals(qz3Var)) {
            n84 n84Var = this.d0;
            if (n84Var != null) {
                tl3.e(fArr, ((vc2) n84Var).b());
            }
            long j = this.P;
            if (!vn2.a(j, 0L)) {
                float[] fArr2 = i0;
                tl3.d(fArr2);
                tl3.f(fArr2, (int) (j >> 32), (int) (j & 4294967295L));
                tl3.e(fArr, fArr2);
            }
            this = this.G;
            this.getClass();
        }
    }

    @Override // com.aibrowser.runtime.gj3
    public final boolean y0() {
        return this.N != null;
    }

    public final void y1(k82 k82Var, boolean z) {
        q84 q84Var;
        nu3 nu3Var;
        Reference referencePoll;
        k70 k70Var;
        nu3 nu3Var2;
        Reference referencePoll2;
        Object obj;
        i63 i63Var = this.E;
        boolean z2 = (!z && this.J == k82Var && qp2.o(this.K, i63Var.I) && this.L == i63Var.J) ? false : true;
        this.K = i63Var.I;
        this.L = i63Var.J;
        boolean zI = i63Var.I();
        lz3 lz3Var = this.b0;
        n84 vc2Var = null;
        if (!zI || k82Var == null) {
            this.J = null;
            n84 n84Var = this.d0;
            if (n84Var != null) {
                vc2 vc2Var2 = (vc2) n84Var;
                if (!hw2.r(vc2Var2.b())) {
                    i63Var.O(this);
                }
                vc2Var2.n = null;
                vc2Var2.o = null;
                vc2Var2.q = true;
                vc2Var2.f(false);
                rc2 rc2Var = vc2Var2.l;
                if (rc2Var != null) {
                    rc2Var.a(vc2Var2.k);
                    sd sdVar = vc2Var2.m;
                    gm2 gm2Var = sdVar.z0;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) gm2Var.l;
                        nu3Var = (nu3) gm2Var.k;
                        referencePoll = referenceQueue.poll();
                        if (referencePoll != null) {
                            nu3Var.j(referencePoll);
                        }
                    } while (referencePoll != null);
                    nu3Var.b(new WeakReference(vc2Var2, (ReferenceQueue) gm2Var.l));
                    sdVar.K.k(vc2Var2);
                }
                this.d0 = null;
                i63Var.T = true;
                lz3Var.a();
                if (Y0().x && i63Var.J() && (q84Var = i63Var.x) != null) {
                    ((sd) q84Var).v(i63Var);
                }
            }
            this.c0 = false;
            return;
        }
        this.J = k82Var;
        if (this.d0 != null) {
            if (z2) {
                z1(true);
                return;
            }
            return;
        }
        q84 q84VarA = l63.a(i63Var);
        k70 k70Var2 = this.a0;
        if (k70Var2 == null) {
            k70 k70Var3 = new k70(this, new lz3(this, (byte) 0), (byte) 9);
            this.a0 = k70Var3;
            k70Var = k70Var3;
        } else {
            k70Var = k70Var2;
        }
        sd sdVar2 = (sd) q84VarA;
        gm2 gm2Var2 = sdVar2.z0;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) gm2Var2.l;
            nu3Var2 = (nu3) gm2Var2.k;
            referencePoll2 = referenceQueue2.poll();
            if (referencePoll2 != null) {
                nu3Var2.j(referencePoll2);
            }
        } while (referencePoll2 != null);
        do {
            int i = nu3Var2.m;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) nu3Var2.k(i - 1)).get();
        } while (obj == null);
        n84 n84Var2 = (n84) obj;
        if (n84Var2 != null) {
            vc2 vc2Var3 = (vc2) n84Var2;
            rc2 rc2Var2 = vc2Var3.l;
            if (rc2Var2 != null) {
                if (!vc2Var3.k.s) {
                    rl2.a("layer should have been released before reuse");
                }
                vc2Var3.k = rc2Var2.b();
                vc2Var3.q = false;
                vc2Var3.n = k70Var;
                vc2Var3.o = lz3Var;
                vc2Var3.A = false;
                vc2Var3.B = false;
                vc2Var3.C = true;
                tl3.d(vc2Var3.r);
                float[] fArr = vc2Var3.s;
                if (fArr != null) {
                    tl3.d(fArr);
                }
                vc2Var3.y = wf6.b;
                vc2Var3.D = false;
                vc2Var3.p = 9223372034707292159L;
                vc2Var3.z = null;
                vc2Var3.x = 0;
                vc2Var = n84Var2;
            } else {
                rl2.c("currently reuse is only supported when we manage the layer lifecycle");
                lw.m();
            }
        } else {
            vc2Var = new vc2(sdVar2.getGraphicsContext().b(), sdVar2.getGraphicsContext(), sdVar2, k70Var, lz3Var);
        }
        vc2 vc2Var4 = (vc2) vc2Var;
        vc2Var4.e(this.m);
        vc2Var4.d(this.P);
        this.d0 = vc2Var;
        z1(true);
        i63Var.T = true;
        lz3Var.a();
    }

    @Override // com.aibrowser.runtime.gj3, com.aibrowser.runtime.r84
    public final boolean z() {
        return (this.d0 == null || this.H || !this.E.I()) ? false : true;
    }

    @Override // com.aibrowser.runtime.gj3
    public final i63 z0() {
        return this.E;
    }

    public final void z1(boolean z) {
        long j;
        int i;
        boolean z2;
        i63 i63Var;
        z72 z72Var;
        int i2;
        z72 z72Var2;
        n84 n84Var = this.d0;
        k82 k82Var = this.J;
        if (n84Var == null) {
            if (k82Var == null) {
                return;
            }
            rl2.b("null layer with a non-null layerBlock");
            return;
        }
        if (k82Var == null) {
            rl2.c("updateLayerParameters requires a non-null layerBlock");
            lw.m();
            return;
        }
        p65 p65Var = g0;
        p65Var.b();
        i63 i63Var2 = this.E;
        p65Var.D = i63Var2.I;
        p65Var.E = i63Var2.J;
        p65Var.B = fo2.D(this.m);
        i15 i15Var = new i15();
        ((sd) l63.a(i63Var2)).getSnapshotObserver().a.d(this, e0, new q00(k82Var, this, i15Var, (byte) 2));
        l53 l53Var = this.S;
        if (l53Var == null) {
            l53Var = new l53();
            this.S = l53Var;
        }
        l53 l53Var2 = h0;
        l53Var2.getClass();
        l53Var2.a = l53Var.a;
        l53Var2.b = l53Var.b;
        l53Var2.c = l53Var.c;
        l53Var2.d = l53Var.d;
        l53Var2.e = l53Var.e;
        l53Var2.f = l53Var.f;
        l53Var2.g = l53Var.g;
        l53Var2.h = l53Var.h;
        l53Var2.i = l53Var.i;
        l53Var.a = p65Var.l;
        l53Var.b = p65Var.m;
        l53Var.c = p65Var.o;
        l53Var.d = p65Var.p;
        l53Var.e = p65Var.t;
        l53Var.f = p65Var.u;
        l53Var.g = p65Var.v;
        l53Var.h = p65Var.w;
        l53Var.i = p65Var.x;
        vc2 vc2Var = (vc2) n84Var;
        sd sdVar = vc2Var.m;
        int i3 = p65Var.k | vc2Var.x;
        vc2Var.v = p65Var.E;
        wc1 wc1Var = p65Var.D;
        vc2Var.u = wc1Var;
        float f = 0.0f;
        if ((1048576 & i3) != 0) {
            sc2 sc2Var = vc2Var.k;
            p65Var.C.getClass();
            int iB0 = wc1Var.B0(0.0f);
            p65Var.C.getClass();
            int iB1 = wc1Var.B0(0.0f);
            p65Var.C.getClass();
            int iB2 = wc1Var.B0(0.0f);
            p65Var.C.getClass();
            int iB3 = wc1Var.B0(0.0f);
            sc2Var.v = iB0;
            sc2Var.w = iB1;
            sc2Var.x = iB2;
            sc2Var.y = iB3;
            xc2 xc2Var = sc2Var.a;
            if (iB0 < 0 || iB1 < 0 || iB2 < 0 || iB3 < 0) {
                StringBuilder sbQ = ps4.q("Outsets cannot be negative! Left: ", iB0, ", Top: ", iB1, ", Right: ");
                sbQ.append(iB2);
                sbQ.append(", Bottom: ");
                sbQ.append(iB3);
                ql2.a(sbQ.toString());
            }
            int i4 = xc2Var.x;
            if (iB0 != i4 || iB1 != xc2Var.y || iB2 != xc2Var.z || iB3 != xc2Var.A) {
                boolean z3 = (iB0 == i4 && iB1 == xc2Var.y) ? false : true;
                xc2Var.x = iB0;
                xc2Var.y = iB1;
                xc2Var.z = iB2;
                xc2Var.A = iB3;
                xc2Var.e();
                if (z3) {
                    xc2Var.d();
                }
            }
            vc2Var.c();
        } else {
            i63Var2 = i63Var2;
            f = 0.0f;
        }
        int i5 = i3 & 4096;
        if (i5 != 0) {
            vc2Var.y = p65Var.x;
        }
        if ((i3 & 1) != 0) {
            sc2 sc2Var2 = vc2Var.k;
            float f2 = p65Var.l;
            xc2 xc2Var2 = sc2Var2.a;
            if (xc2Var2.l != f2) {
                xc2Var2.l = f2;
                xc2Var2.c.setScaleX(f2);
            }
        }
        if ((i3 & 2) != 0) {
            sc2 sc2Var3 = vc2Var.k;
            float f3 = p65Var.m;
            xc2 xc2Var3 = sc2Var3.a;
            if (xc2Var3.m != f3) {
                xc2Var3.m = f3;
                xc2Var3.c.setScaleY(f3);
            }
        }
        if ((i3 & 4) != 0) {
            sc2 sc2Var4 = vc2Var.k;
            float f4 = p65Var.n;
            xc2 xc2Var4 = sc2Var4.a;
            if (xc2Var4.h != f4) {
                xc2Var4.h = f4;
                xc2Var4.c.setAlpha(f4);
            }
        }
        if ((i3 & 8) != 0) {
            sc2 sc2Var5 = vc2Var.k;
            float f5 = p65Var.o;
            xc2 xc2Var5 = sc2Var5.a;
            if (xc2Var5.n != f5) {
                xc2Var5.n = f5;
                xc2Var5.c.setTranslationX(f5);
            }
        }
        if ((i3 & 16) != 0) {
            sc2 sc2Var6 = vc2Var.k;
            float f6 = p65Var.p;
            xc2 xc2Var6 = sc2Var6.a;
            if (xc2Var6.o != f6) {
                xc2Var6.o = f6;
                xc2Var6.c.setTranslationY(f6);
            }
        }
        if ((i3 & 32) != 0) {
            sc2 sc2Var7 = vc2Var.k;
            float f7 = p65Var.q;
            xc2 xc2Var7 = sc2Var7.a;
            if (xc2Var7.p != f7) {
                xc2Var7.p = f7;
                xc2Var7.c.setElevation(f7);
                sc2Var7.g = true;
                sc2Var7.a();
            }
            if (p65Var.q > f && !vc2Var.D && (z72Var2 = vc2Var.o) != null) {
                z72Var2.a();
            }
        }
        if ((i3 & 64) != 0) {
            sc2 sc2Var8 = vc2Var.k;
            long j2 = p65Var.r;
            xc2 xc2Var8 = sc2Var8.a;
            long j3 = xc2Var8.q;
            int i6 = ps0.h;
            if (!pl6.a(j2, j3)) {
                xc2Var8.q = j2;
                xc2Var8.c.setAmbientShadowColor(rl3.X(j2));
            }
        }
        if ((i3 & 128) != 0) {
            sc2 sc2Var9 = vc2Var.k;
            long j4 = p65Var.s;
            xc2 xc2Var9 = sc2Var9.a;
            long j5 = xc2Var9.r;
            int i7 = ps0.h;
            if (!pl6.a(j4, j5)) {
                xc2Var9.r = j4;
                xc2Var9.c.setSpotShadowColor(rl3.X(j4));
            }
        }
        if ((i3 & 1024) != 0) {
            sc2 sc2Var10 = vc2Var.k;
            float f8 = p65Var.v;
            xc2 xc2Var10 = sc2Var10.a;
            if (xc2Var10.u != f8) {
                xc2Var10.u = f8;
                xc2Var10.c.setRotationZ(f8);
            }
        }
        if ((i3 & 256) != 0) {
            sc2 sc2Var11 = vc2Var.k;
            float f9 = p65Var.t;
            xc2 xc2Var11 = sc2Var11.a;
            if (xc2Var11.s != f9) {
                xc2Var11.s = f9;
                xc2Var11.c.setRotationX(f9);
            }
        }
        if ((i3 & 512) != 0) {
            sc2 sc2Var12 = vc2Var.k;
            float f10 = p65Var.u;
            xc2 xc2Var12 = sc2Var12.a;
            if (xc2Var12.t != f10) {
                xc2Var12.t = f10;
                xc2Var12.c.setRotationY(f10);
            }
        }
        if ((i3 & 2048) != 0) {
            sc2 sc2Var13 = vc2Var.k;
            float f11 = p65Var.w;
            xc2 xc2Var13 = sc2Var13.a;
            if (xc2Var13.v != f11) {
                xc2Var13.v = f11;
                xc2Var13.c.setCameraDistance(f11);
            }
        }
        if (i5 != 0) {
            j = 4294967295L;
            boolean zA = wf6.a(vc2Var.y, wf6.b);
            sc2 sc2Var14 = vc2Var.k;
            if (zA) {
                sc2Var14.f(9205357640488583168L);
            } else {
                sc2Var14.f((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (vc2Var.y & 4294967295L)) * ((int) (vc2Var.p & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (vc2Var.y >> 32)) * ((int) (vc2Var.p >> 32)))) << 32));
            }
        } else {
            j = 4294967295L;
        }
        if ((i3 & 16384) != 0) {
            sc2 sc2Var15 = vc2Var.k;
            boolean z4 = p65Var.z;
            if (sc2Var15.A != z4) {
                sc2Var15.A = z4;
                sc2Var15.g = true;
                sc2Var15.a();
            }
        }
        if ((131072 & i3) != 0) {
            xc2 xc2Var14 = vc2Var.k.a;
        }
        if ((262144 & i3) != 0) {
            sc2 sc2Var16 = vc2Var.k;
            g50 g50Var = p65Var.F;
            xc2 xc2Var15 = sc2Var16.a;
            if (!qp2.o(xc2Var15.j, g50Var)) {
                xc2Var15.j = g50Var;
                Paint paint = xc2Var15.e;
                if (paint == null) {
                    paint = new Paint();
                    xc2Var15.e = paint;
                }
                paint.setColorFilter(g50Var != null ? o68.a(g50Var) : null);
                xc2Var15.c();
            }
        }
        if ((524288 & i3) != 0) {
            sc2 sc2Var17 = vc2Var.k;
            int i8 = p65Var.G;
            xc2 xc2Var16 = sc2Var17.a;
            if (xc2Var16.i != i8) {
                xc2Var16.i = i8;
                Paint paint2 = xc2Var16.e;
                if (paint2 == null) {
                    paint2 = new Paint();
                    xc2Var16.e = paint2;
                }
                paint2.setBlendMode(f68.b(i8));
                xc2Var16.c();
            }
        }
        if ((32768 & i3) != 0) {
            sc2 sc2Var18 = vc2Var.k;
            int i9 = p65Var.A;
            if (i9 == 0) {
                i2 = 0;
            } else if (i9 == 1) {
                i2 = 1;
            } else {
                i2 = 2;
                if (i9 != 2) {
                    lw.r("Not supported composition strategy");
                    return;
                }
            }
            xc2 xc2Var17 = sc2Var18.a;
            if (xc2Var17.F != i2) {
                xc2Var17.F = i2;
                xc2Var17.c();
            }
        }
        if ((i3 & 7963) != 0) {
            vc2Var.A = true;
            vc2Var.B = true;
        }
        if (qp2.o(vc2Var.z, p65Var.H)) {
            i = i3;
            z2 = false;
        } else {
            qu2 qu2Var = p65Var.H;
            vc2Var.z = qu2Var;
            if (qu2Var == null) {
                i = i3;
            } else {
                sc2 sc2Var19 = vc2Var.k;
                if (qu2Var instanceof g74) {
                    c15 c15Var = ((g74) qu2Var).b;
                    float f12 = c15Var.a;
                    float f13 = c15Var.b;
                    i = i3;
                    sc2Var19.h(0.0f, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & j), (((long) Float.floatToRawIntBits(c15Var.c - f12)) << 32) | (((long) Float.floatToRawIntBits(c15Var.d - f13)) & j));
                } else {
                    i = i3;
                    if (qu2Var instanceof f74) {
                        gh ghVar = ((f74) qu2Var).b;
                        sc2Var19.k = null;
                        sc2Var19.i = 9205357640488583168L;
                        sc2Var19.h = 0L;
                        sc2Var19.j = f;
                        sc2Var19.g = true;
                        sc2Var19.n = false;
                        sc2Var19.l = ghVar;
                        sc2Var19.a();
                    } else {
                        if (!(qu2Var instanceof h74)) {
                            lw.q();
                            return;
                        }
                        h74 h74Var = (h74) qu2Var;
                        gh ghVar2 = h74Var.c;
                        if (ghVar2 != null) {
                            sc2Var19.k = null;
                            sc2Var19.i = 9205357640488583168L;
                            sc2Var19.h = 0L;
                            sc2Var19.j = 0.0f;
                            sc2Var19.g = true;
                            sc2Var19.n = false;
                            sc2Var19.l = ghVar2;
                            sc2Var19.a();
                        } else {
                            y95 y95Var = h74Var.b;
                            float f14 = y95Var.b;
                            float f15 = y95Var.a;
                            sc2Var19.h(Float.intBitsToFloat((int) (y95Var.h >> 32)), (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f14)) & j), (((long) Float.floatToRawIntBits(y95Var.c - f15)) << 32) | (((long) Float.floatToRawIntBits(y95Var.d - f14)) & j));
                        }
                    }
                }
                if (Build.VERSION.SDK_INT < 33 && (((qu2Var instanceof f74) || ((qu2Var instanceof h74) && !ao2.t(((h74) qu2Var).b))) && (z72Var = vc2Var.o) != null)) {
                    z72Var.a();
                }
            }
            z2 = true;
        }
        vc2Var.x = p65Var.k;
        if (i != 0 || z2) {
            ViewParent parent = sdVar.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(sdVar, sdVar);
            }
            if (sd.l()) {
                sdVar.L(0.0f);
            }
        }
        boolean z5 = this.I;
        this.I = p65Var.z;
        this.M = p65Var.n;
        boolean z6 = l53Var2.a == l53Var.a && l53Var2.b == l53Var.b && l53Var2.c == l53Var.c && l53Var2.d == l53Var.d && l53Var2.e == l53Var.e && l53Var2.f == l53Var.f && l53Var2.g == l53Var.g && l53Var2.h == l53Var.h && wf6.a(l53Var2.i, l53Var.i);
        if (!z || (z6 && z5 == this.I && !i15Var.k)) {
            i63Var = i63Var2;
        } else {
            i63Var = i63Var2;
            q84 q84Var = i63Var.x;
            if (q84Var != null) {
                ((sd) q84Var).v(i63Var);
            }
        }
        if (z6) {
            return;
        }
        i63Var.O(this);
        if (i63Var.Z > 0) {
            sd sdVar2 = (sd) l63.a(i63Var);
            gm2 gm2Var = (gm2) sdVar2.d0.e;
            if (i63Var.Z > 0) {
                ((nu3) gm2Var.k).b(i63Var);
                i63Var.Y = true;
            }
            sdVar2.E(null);
        }
    }

    @Override // com.aibrowser.runtime.gj3
    public final o53 x0() {
        return this;
    }
}
