package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mj3 extends um4 implements vl3, hb, or3 {
    public boolean E;
    public final kj3 F;
    public Object H;
    public final kj3 J;
    public final kj3 K;
    public boolean L;
    public final m63 p;
    public boolean q;
    public boolean u;
    public boolean v;
    public boolean w;
    public tz0 x;
    public k82 z;
    public int r = Integer.MAX_VALUE;
    public int s = Integer.MAX_VALUE;
    public g63 t = g63.m;
    public long y = 0;
    public lj3 A = lj3.m;
    public final cj3 B = new cj3(this);
    public final nu3 C = new nu3(0, new mj3[16]);
    public boolean D = true;
    public boolean G = true;
    public long I = uz0.b(0, 0, 0, 0, 15);

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aibrowser.runtime.kj3] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.aibrowser.runtime.kj3] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.aibrowser.runtime.kj3] */
    public mj3(m63 m63Var) {
        this.p = m63Var;
        final byte b = 0;
        final byte b2 = 1;
        this.F = new z72(this) { // from class: com.aibrowser.runtime.kj3
            public final /* synthetic */ mj3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                ij3 ij3VarW0;
                byte b3 = b;
                nm6 nm6Var = nm6.a;
                tt3 tt3Var = null;
                placementScope = null;
                placementScope = null;
                tm4 placementScope = null;
                mj3 mj3Var = this.l;
                switch (b3) {
                    case 0:
                        m63 m63Var2 = mj3Var.p;
                        m63Var2.h = 0;
                        i63 i63Var = m63Var2.a;
                        nu3 nu3VarA = i63Var.A();
                        Object[] objArr = nu3VarA.k;
                        int i = nu3VarA.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            mj3 mj3Var2 = ((i63) objArr[i2]).Q.q;
                            mj3Var2.getClass();
                            mj3Var2.r = mj3Var2.s;
                            mj3Var2.s = Integer.MAX_VALUE;
                            if (mj3Var2.t == g63.l) {
                                mj3Var2.t = g63.m;
                            }
                        }
                        nu3 nu3VarA2 = i63Var.A();
                        Object[] objArr2 = nu3VarA2.k;
                        int i3 = nu3VarA2.m;
                        for (int i4 = 0; i4 < i3; i4++) {
                            mj3 mj3Var3 = ((i63) objArr2[i4]).Q.q;
                            mj3Var3.getClass();
                            mj3Var3.B.d = false;
                        }
                        zl2 zl2Var = mj3Var.i().m0;
                        if (zl2Var == null) {
                            lw.r("Expected lookahead delegate");
                            return null;
                        }
                        mu3 mu3Var = (mu3) i63Var.n();
                        int i5 = mu3Var.k.m;
                        for (int i6 = 0; i6 < i5; i6++) {
                            i63 i63Var2 = (i63) mu3Var.get(i6);
                            ij3 ij3VarW1 = i63Var2.P.d.W0();
                            if (ij3VarW1 != null) {
                                if (ij3VarW1.y) {
                                    if (tt3Var == null) {
                                        tt3Var = new tt3();
                                    }
                                    tt3Var.a(i63Var2);
                                }
                                ij3VarW1.y = zl2Var.y;
                            }
                        }
                        zl2Var.A0().d();
                        mu3 mu3Var2 = (mu3) i63Var.n();
                        int i7 = mu3Var2.k.m;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                nu3 nu3VarA3 = i63Var.A();
                                Object[] objArr3 = nu3VarA3.k;
                                int i9 = nu3VarA3.m;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    mj3 mj3Var4 = ((i63) objArr3[i10]).Q.q;
                                    mj3Var4.getClass();
                                    int i11 = mj3Var4.r;
                                    int i12 = mj3Var4.s;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        mj3Var4.D0(true);
                                    }
                                }
                                nu3 nu3VarA4 = i63Var.A();
                                Object[] objArr4 = nu3VarA4.k;
                                int i13 = nu3VarA4.m;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    mj3 mj3Var5 = ((i63) objArr4[i14]).Q.q;
                                    mj3Var5.getClass();
                                    cj3 cj3Var = mj3Var5.B;
                                    cj3Var.e = cj3Var.d;
                                }
                                return nm6Var;
                            }
                            i63 i63Var3 = (i63) mu3Var2.get(i8);
                            boolean z = tt3Var != null && tt3Var.e(i63Var3);
                            ij3 ij3VarW2 = i63Var3.P.d.W0();
                            if (ij3VarW2 != null) {
                                ij3VarW2.y = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        ij3 ij3VarW3 = mj3Var.p.a().W0();
                        ij3VarW3.getClass();
                        ij3VarW3.F(mj3Var.I);
                        return nm6Var;
                    default:
                        m63 m63Var3 = mj3Var.p;
                        if (vp2.o(m63Var3.a) || m63Var3.c) {
                            qz3 qz3Var = m63Var3.a().G;
                            if (qz3Var != null) {
                                placementScope = qz3Var.z;
                            }
                        } else {
                            qz3 qz3Var2 = m63Var3.a().G;
                            if (qz3Var2 != null && (ij3VarW0 = qz3Var2.W0()) != null) {
                                placementScope = ij3VarW0.z;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((sd) l63.a(m63Var3.a)).getPlacementScope();
                        }
                        ij3 ij3VarW4 = m63Var3.a().W0();
                        ij3VarW4.getClass();
                        tm4.g(placementScope, ij3VarW4, mj3Var.y);
                        return nm6Var;
                }
            }
        };
        this.H = m63Var.p.B;
        this.J = new z72(this) { // from class: com.aibrowser.runtime.kj3
            public final /* synthetic */ mj3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                ij3 ij3VarW0;
                byte b3 = b2;
                nm6 nm6Var = nm6.a;
                tt3 tt3Var = null;
                placementScope = null;
                placementScope = null;
                tm4 placementScope = null;
                mj3 mj3Var = this.l;
                switch (b3) {
                    case 0:
                        m63 m63Var2 = mj3Var.p;
                        m63Var2.h = 0;
                        i63 i63Var = m63Var2.a;
                        nu3 nu3VarA = i63Var.A();
                        Object[] objArr = nu3VarA.k;
                        int i = nu3VarA.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            mj3 mj3Var2 = ((i63) objArr[i2]).Q.q;
                            mj3Var2.getClass();
                            mj3Var2.r = mj3Var2.s;
                            mj3Var2.s = Integer.MAX_VALUE;
                            if (mj3Var2.t == g63.l) {
                                mj3Var2.t = g63.m;
                            }
                        }
                        nu3 nu3VarA2 = i63Var.A();
                        Object[] objArr2 = nu3VarA2.k;
                        int i3 = nu3VarA2.m;
                        for (int i4 = 0; i4 < i3; i4++) {
                            mj3 mj3Var3 = ((i63) objArr2[i4]).Q.q;
                            mj3Var3.getClass();
                            mj3Var3.B.d = false;
                        }
                        zl2 zl2Var = mj3Var.i().m0;
                        if (zl2Var == null) {
                            lw.r("Expected lookahead delegate");
                            return null;
                        }
                        mu3 mu3Var = (mu3) i63Var.n();
                        int i5 = mu3Var.k.m;
                        for (int i6 = 0; i6 < i5; i6++) {
                            i63 i63Var2 = (i63) mu3Var.get(i6);
                            ij3 ij3VarW1 = i63Var2.P.d.W0();
                            if (ij3VarW1 != null) {
                                if (ij3VarW1.y) {
                                    if (tt3Var == null) {
                                        tt3Var = new tt3();
                                    }
                                    tt3Var.a(i63Var2);
                                }
                                ij3VarW1.y = zl2Var.y;
                            }
                        }
                        zl2Var.A0().d();
                        mu3 mu3Var2 = (mu3) i63Var.n();
                        int i7 = mu3Var2.k.m;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                nu3 nu3VarA3 = i63Var.A();
                                Object[] objArr3 = nu3VarA3.k;
                                int i9 = nu3VarA3.m;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    mj3 mj3Var4 = ((i63) objArr3[i10]).Q.q;
                                    mj3Var4.getClass();
                                    int i11 = mj3Var4.r;
                                    int i12 = mj3Var4.s;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        mj3Var4.D0(true);
                                    }
                                }
                                nu3 nu3VarA4 = i63Var.A();
                                Object[] objArr4 = nu3VarA4.k;
                                int i13 = nu3VarA4.m;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    mj3 mj3Var5 = ((i63) objArr4[i14]).Q.q;
                                    mj3Var5.getClass();
                                    cj3 cj3Var = mj3Var5.B;
                                    cj3Var.e = cj3Var.d;
                                }
                                return nm6Var;
                            }
                            i63 i63Var3 = (i63) mu3Var2.get(i8);
                            boolean z = tt3Var != null && tt3Var.e(i63Var3);
                            ij3 ij3VarW2 = i63Var3.P.d.W0();
                            if (ij3VarW2 != null) {
                                ij3VarW2.y = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        ij3 ij3VarW3 = mj3Var.p.a().W0();
                        ij3VarW3.getClass();
                        ij3VarW3.F(mj3Var.I);
                        return nm6Var;
                    default:
                        m63 m63Var3 = mj3Var.p;
                        if (vp2.o(m63Var3.a) || m63Var3.c) {
                            qz3 qz3Var = m63Var3.a().G;
                            if (qz3Var != null) {
                                placementScope = qz3Var.z;
                            }
                        } else {
                            qz3 qz3Var2 = m63Var3.a().G;
                            if (qz3Var2 != null && (ij3VarW0 = qz3Var2.W0()) != null) {
                                placementScope = ij3VarW0.z;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((sd) l63.a(m63Var3.a)).getPlacementScope();
                        }
                        ij3 ij3VarW4 = m63Var3.a().W0();
                        ij3VarW4.getClass();
                        tm4.g(placementScope, ij3VarW4, mj3Var.y);
                        return nm6Var;
                }
            }
        };
        final byte b3 = 2;
        this.K = new z72(this) { // from class: com.aibrowser.runtime.kj3
            public final /* synthetic */ mj3 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                ij3 ij3VarW0;
                byte b4 = b3;
                nm6 nm6Var = nm6.a;
                tt3 tt3Var = null;
                placementScope = null;
                placementScope = null;
                tm4 placementScope = null;
                mj3 mj3Var = this.l;
                switch (b4) {
                    case 0:
                        m63 m63Var2 = mj3Var.p;
                        m63Var2.h = 0;
                        i63 i63Var = m63Var2.a;
                        nu3 nu3VarA = i63Var.A();
                        Object[] objArr = nu3VarA.k;
                        int i = nu3VarA.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            mj3 mj3Var2 = ((i63) objArr[i2]).Q.q;
                            mj3Var2.getClass();
                            mj3Var2.r = mj3Var2.s;
                            mj3Var2.s = Integer.MAX_VALUE;
                            if (mj3Var2.t == g63.l) {
                                mj3Var2.t = g63.m;
                            }
                        }
                        nu3 nu3VarA2 = i63Var.A();
                        Object[] objArr2 = nu3VarA2.k;
                        int i3 = nu3VarA2.m;
                        for (int i4 = 0; i4 < i3; i4++) {
                            mj3 mj3Var3 = ((i63) objArr2[i4]).Q.q;
                            mj3Var3.getClass();
                            mj3Var3.B.d = false;
                        }
                        zl2 zl2Var = mj3Var.i().m0;
                        if (zl2Var == null) {
                            lw.r("Expected lookahead delegate");
                            return null;
                        }
                        mu3 mu3Var = (mu3) i63Var.n();
                        int i5 = mu3Var.k.m;
                        for (int i6 = 0; i6 < i5; i6++) {
                            i63 i63Var2 = (i63) mu3Var.get(i6);
                            ij3 ij3VarW1 = i63Var2.P.d.W0();
                            if (ij3VarW1 != null) {
                                if (ij3VarW1.y) {
                                    if (tt3Var == null) {
                                        tt3Var = new tt3();
                                    }
                                    tt3Var.a(i63Var2);
                                }
                                ij3VarW1.y = zl2Var.y;
                            }
                        }
                        zl2Var.A0().d();
                        mu3 mu3Var2 = (mu3) i63Var.n();
                        int i7 = mu3Var2.k.m;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                nu3 nu3VarA3 = i63Var.A();
                                Object[] objArr3 = nu3VarA3.k;
                                int i9 = nu3VarA3.m;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    mj3 mj3Var4 = ((i63) objArr3[i10]).Q.q;
                                    mj3Var4.getClass();
                                    int i11 = mj3Var4.r;
                                    int i12 = mj3Var4.s;
                                    if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                                        mj3Var4.D0(true);
                                    }
                                }
                                nu3 nu3VarA4 = i63Var.A();
                                Object[] objArr4 = nu3VarA4.k;
                                int i13 = nu3VarA4.m;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    mj3 mj3Var5 = ((i63) objArr4[i14]).Q.q;
                                    mj3Var5.getClass();
                                    cj3 cj3Var = mj3Var5.B;
                                    cj3Var.e = cj3Var.d;
                                }
                                return nm6Var;
                            }
                            i63 i63Var3 = (i63) mu3Var2.get(i8);
                            boolean z = tt3Var != null && tt3Var.e(i63Var3);
                            ij3 ij3VarW2 = i63Var3.P.d.W0();
                            if (ij3VarW2 != null) {
                                ij3VarW2.y = z;
                            }
                            i8++;
                        }
                        break;
                    case 1:
                        ij3 ij3VarW3 = mj3Var.p.a().W0();
                        ij3VarW3.getClass();
                        ij3VarW3.F(mj3Var.I);
                        return nm6Var;
                    default:
                        m63 m63Var3 = mj3Var.p;
                        if (vp2.o(m63Var3.a) || m63Var3.c) {
                            qz3 qz3Var = m63Var3.a().G;
                            if (qz3Var != null) {
                                placementScope = qz3Var.z;
                            }
                        } else {
                            qz3 qz3Var2 = m63Var3.a().G;
                            if (qz3Var2 != null && (ij3VarW0 = qz3Var2.W0()) != null) {
                                placementScope = ij3VarW0.z;
                            }
                        }
                        if (placementScope == null) {
                            placementScope = ((sd) l63.a(m63Var3.a)).getPlacementScope();
                        }
                        ij3 ij3VarW4 = m63Var3.a().W0();
                        ij3VarW4.getClass();
                        tm4.g(placementScope, ij3VarW4, mj3Var.y);
                        return nm6Var;
                }
            }
        };
    }

    public final boolean A0() {
        return this.A != lj3.m;
    }

    public final void D0(boolean z) {
        if (z && t0()) {
            return;
        }
        if (z || t0()) {
            this.A = lj3.m;
            nu3 nu3VarA = this.p.a.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                mj3 mj3Var = ((i63) objArr[i2]).Q.q;
                mj3Var.getClass();
                mj3Var.D0(true);
            }
        }
    }

    public final void E0() {
        lj3 lj3Var = this.A;
        m63 m63Var = this.p;
        boolean z = m63Var.c;
        i63 i63Var = m63Var.a;
        lj3 lj3Var2 = lj3.k;
        if (z) {
            this.A = lj3.l;
        } else {
            this.A = lj3Var2;
        }
        if (lj3Var != lj3Var2 && m63Var.e) {
            i63.U(i63Var, true, 6);
        }
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            mj3 mj3Var = i63Var2.Q.q;
            if (mj3Var == null) {
                lw.n("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                return;
            }
            if (mj3Var.s != Integer.MAX_VALUE) {
                mj3Var.E0();
                i63.X(i63Var2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        g63 g63Var;
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        i63 i63VarU = i63Var.u();
        if ((i63VarU != null ? i63VarU.Q.d : null) == e63.l) {
            m63Var.b = false;
        } else {
            i63 i63VarU2 = i63Var2.u();
            if ((i63VarU2 != null ? i63VarU2.Q.d : null) == e63.n) {
                m63Var.b = false;
            }
        }
        i63 i63VarU3 = i63Var2.u();
        g63 g63Var2 = g63.m;
        if (i63VarU3 != null) {
            m63 m63Var2 = i63VarU3.Q;
            if (this.t != g63Var2 && !i63Var2.O) {
                rl2.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = m63Var2.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                g63Var = g63.k;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    lw.s("Measurable could be only measured from the parent's measure or layout block. Parents state is ", m63Var2.d);
                    return null;
                }
                g63Var = g63.l;
            }
            this.t = g63Var;
        } else {
            this.t = g63Var2;
        }
        if (i63Var2.M == g63Var2) {
            i63Var2.e();
        }
        Q0(j);
        return this;
    }

    public final void F0() {
        m63 m63Var = this.p;
        if (m63Var.o > 0) {
            nu3 nu3VarA = m63Var.a.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                i63 i63Var = (i63) objArr[i2];
                m63 m63Var2 = i63Var.Q;
                if ((m63Var2.m || m63Var2.n) && !m63Var2.f) {
                    i63Var.T(false);
                }
                mj3 mj3Var = m63Var2.q;
                if (mj3Var != null) {
                    mj3Var.F0();
                }
            }
        }
    }

    public final void H0() {
        if (this.A == lj3.m) {
            m63 m63Var = this.p;
            if (vp2.o(m63Var.a)) {
                return;
            }
            m63Var.c = true;
        }
    }

    public final void I0() {
        this.A = lj3.k;
    }

    @Override // com.aibrowser.runtime.um4, com.aibrowser.runtime.vl3
    public final Object J() {
        return this.H;
    }

    @Override // com.aibrowser.runtime.or3
    public final void L(boolean z) {
        ij3 ij3VarW0;
        m63 m63Var = this.p;
        ij3 ij3VarW1 = m63Var.a().W0();
        if (Boolean.valueOf(z).equals(ij3VarW1 != null ? Boolean.valueOf(ij3VarW1.v) : null) || (ij3VarW0 = m63Var.a().W0()) == null) {
            return;
        }
        ij3VarW0.v = z;
    }

    public final void L0() {
        g63 g63Var;
        m63 m63Var = this.p;
        i63.U(m63Var.a, false, 7);
        i63 i63Var = m63Var.a;
        i63 i63VarU = i63Var.u();
        if (i63VarU == null || i63Var.M != g63.m) {
            return;
        }
        int iOrdinal = i63VarU.Q.d.ordinal();
        if (iOrdinal != 0) {
            g63Var = iOrdinal != 2 ? i63VarU.M : g63.l;
        } else {
            g63Var = g63.k;
        }
        i63Var.M = g63Var;
    }

    public final void M0() {
        this.s = Integer.MAX_VALUE;
        this.r = Integer.MAX_VALUE;
        this.A = lj3.m;
    }

    @Override // com.aibrowser.runtime.hb
    public final void N() {
        this.E = true;
        cj3 cj3Var = this.B;
        cj3Var.i();
        m63 m63Var = this.p;
        boolean z = m63Var.f;
        i63 i63Var = m63Var.a;
        if (z) {
            nu3 nu3VarA = i63Var.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                i63 i63Var2 = (i63) objArr[i2];
                m63 m63Var2 = i63Var2.Q;
                if (m63Var2.e && i63Var2.s() == g63.k) {
                    mj3 mj3Var = m63Var2.q;
                    mj3Var.getClass();
                    mj3 mj3Var2 = m63Var2.q;
                    tz0 tz0VarP0 = mj3Var2 != null ? mj3Var2.p0() : null;
                    tz0VarP0.getClass();
                    if (mj3Var.Q0(tz0VarP0.a)) {
                        i63.U(i63Var, false, 7);
                    }
                }
            }
        }
        zl2 zl2Var = i().m0;
        zl2Var.getClass();
        if (m63Var.g || (!this.u && !zl2Var.y && m63Var.f)) {
            m63Var.f = false;
            e63 e63Var = m63Var.d;
            m63Var.d = e63.n;
            m63Var.h(false);
            s84 snapshotObserver = ((sd) l63.a(i63Var)).getSnapshotObserver();
            snapshotObserver.a.d(i63Var, snapshotObserver.h, this.F);
            m63Var.d = e63Var;
            if (m63Var.m && zl2Var.y) {
                requestLayout();
            }
            m63Var.g = false;
        }
        if (cj3Var.d) {
            cj3Var.e = true;
        }
        if (cj3Var.b && cj3Var.f()) {
            cj3Var.h();
        }
        this.E = false;
    }

    public final void N0() {
        e63 e63Var;
        this.L = true;
        m63 m63Var = this.p;
        i63 i63VarU = m63Var.a.u();
        lj3 lj3Var = this.A;
        if ((lj3Var != lj3.k && !m63Var.c) || (lj3Var != lj3.l && m63Var.c)) {
            E0();
            if (this.q && i63VarU != null) {
                i63VarU.T(false);
            }
        }
        if (i63VarU != null) {
            m63 m63Var2 = i63VarU.Q;
            if (!this.q && ((e63Var = m63Var2.d) == e63.m || e63Var == e63.n)) {
                if (this.s != Integer.MAX_VALUE) {
                    rl2.b("Place was called on a node which was placed already");
                }
                int i = m63Var2.h;
                this.s = i;
                m63Var2.h = i + 1;
            }
        } else {
            this.s = 0;
        }
        N();
    }

    public final void O0(long j) {
        m63 m63Var = this.p;
        m63Var.d = e63.l;
        m63Var.e = false;
        this.I = j;
        i63 i63Var = m63Var.a;
        s84 snapshotObserver = ((sd) l63.a(i63Var)).getSnapshotObserver();
        snapshotObserver.a.d(i63Var, snapshotObserver.b, this.J);
        m63Var.f = true;
        m63Var.g = true;
        boolean zO = vp2.o(i63Var);
        zl3 zl3Var = m63Var.p;
        if (zO) {
            zl3Var.F = true;
            zl3Var.G = true;
        } else {
            zl3Var.E = true;
        }
        m63Var.d = e63.o;
    }

    public final void P0(long j, k82 k82Var) throws Throwable {
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        try {
            i63 i63VarU = i63Var.u();
            e63 e63Var = i63VarU != null ? i63VarU.Q.d : null;
            e63 e63Var2 = e63.n;
            if (e63Var == e63Var2) {
                m63Var.c = false;
            }
            if (i63Var2.a0) {
                rl2.a("place is called on a deactivated node");
            }
            m63Var.d = e63Var2;
            this.v = true;
            this.L = false;
            if (!vn2.a(j, this.y)) {
                if (m63Var.n || m63Var.m) {
                    m63Var.f = true;
                }
                F0();
            }
            q84 q84VarA = l63.a(i63Var2);
            this.y = j;
            if (m63Var.f || !A0()) {
                m63Var.g(false);
                this.B.g = false;
                s84 snapshotObserver = ((sd) q84VarA).getSnapshotObserver();
                snapshotObserver.a.d(i63Var2, snapshotObserver.g, this.K);
            } else {
                ij3 ij3VarW0 = m63Var.a().W0();
                ij3VarW0.getClass();
                ij3VarW0.P0(vn2.c(j, ij3VarW0.o));
                N0();
            }
            this.z = k82Var;
            m63Var.d = e63.o;
        } catch (Throwable th) {
            i63Var.Z(th);
            throw null;
        }
    }

    public final boolean Q0(long j) {
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        try {
            if (i63Var.a0) {
                rl2.a("measure is called on a deactivated node");
            }
            i63 i63VarU = i63Var2.u();
            i63Var2.O = i63Var2.O || (i63VarU != null && i63VarU.O);
            if (!i63Var2.Q.e) {
                tz0 tz0Var = this.x;
                if (tz0Var == null ? false : tz0.b(tz0Var.a, j)) {
                    q84 q84Var = i63Var2.x;
                    if (q84Var != null) {
                        ((sd) q84Var).g(i63Var2, true);
                    }
                    i63Var2.Y();
                    return false;
                }
            }
            this.x = new tz0(j);
            k0(j);
            this.B.f = false;
            nu3 nu3VarA = i63Var2.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                mj3 mj3Var = ((i63) objArr[i2]).Q.q;
                mj3Var.getClass();
                mj3Var.B.c = false;
            }
            long j2 = this.w ? this.m : -9223372034707292160L;
            this.w = true;
            ij3 ij3VarW0 = m63Var.a().W0();
            if (ij3VarW0 == null) {
                rl2.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            mj3 mj3Var2 = m63Var.q;
            if (mj3Var2 != null) {
                mj3Var2.O0(j);
            }
            j0((((long) ij3VarW0.k) << 32) | (((long) ij3VarW0.l) & 4294967295L));
            return (((int) (j2 >> 32)) == ij3VarW0.k && ((int) (j2 & 4294967295L)) == ij3VarW0.l) ? false : true;
        } catch (Throwable th) {
            i63Var.Z(th);
            throw null;
        }
    }

    public final void R0() {
        i63 i63VarU;
        try {
            this.q = true;
            if (!this.v) {
                rl2.b("replace() called on item that was not placed");
            }
            this.L = false;
            boolean zA0 = A0();
            P0(this.y, this.z);
            if (zA0 && !this.L && (i63VarU = this.p.a.u()) != null) {
                i63VarU.T(false);
            }
        } finally {
            this.q = false;
        }
    }

    public final void S0() {
        this.D = true;
    }

    public final void T0() {
        this.t = g63.m;
    }

    @Override // com.aibrowser.runtime.hb
    public final void U() {
        i63.U(this.p.a, false, 7);
    }

    public final void U0() {
        this.s = Integer.MAX_VALUE;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        L0();
        ij3 ij3VarW0 = this.p.a().W0();
        ij3VarW0.getClass();
        return ij3VarW0.V(i);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final boolean V0() {
        Object obj = this.H;
        m63 m63Var = this.p;
        if (obj == null) {
            ij3 ij3VarW0 = m63Var.a().W0();
            ij3VarW0.getClass();
            if (ij3VarW0.E.J() != null) {
                if (this.G) {
                    this.G = false;
                    ij3 ij3VarW1 = m63Var.a().W0();
                    ij3VarW1.getClass();
                    this.H = ij3VarW1.E.J();
                    return true;
                }
            }
        } else if (this.G) {
            this.G = false;
            ij3 ij3VarW2 = m63Var.a().W0();
            ij3VarW2.getClass();
            this.H = ij3VarW2.E.J();
            return true;
        }
        return false;
    }

    @Override // com.aibrowser.runtime.um4
    public final int W(cb cbVar) {
        m63 m63Var = this.p;
        i63 i63VarU = m63Var.a.u();
        e63 e63Var = i63VarU != null ? i63VarU.Q.d : null;
        e63 e63Var2 = e63.l;
        cj3 cj3Var = this.B;
        if (e63Var == e63Var2) {
            cj3Var.c = true;
        } else {
            i63 i63VarU2 = m63Var.a.u();
            if ((i63VarU2 != null ? i63VarU2.Q.d : null) == e63.n) {
                cj3Var.d = true;
            }
        }
        this.u = true;
        ij3 ij3VarW0 = m63Var.a().W0();
        ij3VarW0.getClass();
        int iW = ij3VarW0.W(cbVar);
        this.u = false;
        return iW;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        L0();
        ij3 ij3VarW0 = this.p.a().W0();
        ij3VarW0.getClass();
        return ij3VarW0.b(i);
    }

    @Override // com.aibrowser.runtime.hb
    public final gb c() {
        return this.B;
    }

    @Override // com.aibrowser.runtime.hb
    public final void d(f0 f0Var) {
        nu3 nu3VarA = this.p.a.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            mj3 mj3Var = ((i63) objArr[i2]).Q.q;
            mj3Var.getClass();
            f0Var.A(mj3Var);
        }
    }

    @Override // com.aibrowser.runtime.um4
    public final void h0(long j, float f, k82 k82Var) throws Throwable {
        P0(j, k82Var);
    }

    @Override // com.aibrowser.runtime.hb
    public final am2 i() {
        return this.p.a.P.c;
    }

    @Override // com.aibrowser.runtime.hb
    public final hb k() {
        m63 m63Var;
        i63 i63VarU = this.p.a.u();
        if (i63VarU == null || (m63Var = i63VarU.Q) == null) {
            return null;
        }
        return m63Var.q;
    }

    public final List n0() {
        m63 m63Var = this.p;
        m63Var.a.n();
        boolean z = this.D;
        nu3 nu3Var = this.C;
        if (!z) {
            return nu3Var.f();
        }
        i63 i63Var = m63Var.a;
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            if (nu3Var.m <= i2) {
                mj3 mj3Var = i63Var2.Q.q;
                mj3Var.getClass();
                nu3Var.b(mj3Var);
            } else {
                mj3 mj3Var2 = i63Var2.Q.q;
                mj3Var2.getClass();
                Object[] objArr2 = nu3Var.k;
                Object obj = objArr2[i2];
                objArr2[i2] = mj3Var2;
            }
        }
        nu3Var.l(((mu3) i63Var.n()).k.m, nu3Var.m);
        this.D = false;
        return nu3Var.f();
    }

    public final tz0 p0() {
        return this.x;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        L0();
        ij3 ij3VarW0 = this.p.a().W0();
        ij3VarW0.getClass();
        return ij3VarW0.q(i);
    }

    public final boolean q0() {
        return this.E;
    }

    @Override // com.aibrowser.runtime.hb
    public final int r() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.hb
    public final void requestLayout() {
        this.p.a.T(false);
    }

    public final g63 s0() {
        return this.t;
    }

    public final boolean t0() {
        m63 m63Var = this.p;
        return vp2.o(m63Var.a) || m63Var.c;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        L0();
        ij3 ij3VarW0 = this.p.a().W0();
        ij3VarW0.getClass();
        return ij3VarW0.w(i);
    }

    public final boolean x0() {
        return this.v;
    }

    public final void y0(boolean z) {
        i63 i63VarU;
        m63 m63Var = this.p;
        i63 i63VarU2 = m63Var.a.u();
        g63 g63Var = m63Var.a.M;
        if (i63VarU2 == null || g63Var == g63.m) {
            return;
        }
        while (i63VarU2.M == g63Var && (i63VarU = i63VarU2.u()) != null) {
            i63VarU2 = i63VarU;
        }
        int iOrdinal = g63Var.ordinal();
        if (iOrdinal == 0) {
            if (i63VarU2.r != null) {
                i63.U(i63VarU2, z, 6);
                return;
            } else {
                i63.W(i63VarU2, z, 6);
                return;
            }
        }
        if (iOrdinal != 1) {
            lw.r("Intrinsics isn't used by the parent");
        } else if (i63VarU2.r != null) {
            i63VarU2.T(z);
        } else {
            i63VarU2.V(z);
        }
    }

    public final void z0() {
        this.G = true;
    }
}
