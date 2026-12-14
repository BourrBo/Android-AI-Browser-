package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zl3 extends um4 implements vl3, hb, or3 {
    public Object B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean K;
    public final yl3 M;
    public final yl3 N;
    public float O;
    public boolean P;
    public k82 Q;
    public float S;
    public final yl3 T;
    public boolean U;
    public final m63 p;
    public boolean q;
    public boolean t;
    public boolean u;
    public boolean w;
    public k82 y;
    public float z;
    public int r = Integer.MAX_VALUE;
    public int s = Integer.MAX_VALUE;
    public g63 v = g63.m;
    public long x = 0;
    public boolean A = true;
    public final j63 H = new j63(this);
    public final nu3 I = new nu3(0, new zl3[16]);
    public boolean J = true;
    public long L = uz0.b(0, 0, 0, 0, 15);
    public long R = 0;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.aibrowser.runtime.yl3] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.aibrowser.runtime.yl3] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.aibrowser.runtime.yl3] */
    public zl3(m63 m63Var) {
        this.p = m63Var;
        final byte b = 1;
        final byte b2 = 0;
        this.M = new z72(this) { // from class: com.aibrowser.runtime.yl3
            public final /* synthetic */ zl3 l;

            {
                this.l = this;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                boolean z;
                byte b3 = b2;
                tt3 tt3Var = null;
                nm6 nm6Var = nm6.a;
                zl3 zl3Var = this.l;
                switch (b3) {
                    case 0:
                        zl3Var.p.a().F(zl3Var.L);
                        break;
                    case 1:
                        m63 m63Var2 = zl3Var.p;
                        m63Var2.i = 0;
                        i63 i63Var = m63Var2.a;
                        nu3 nu3VarA = i63Var.A();
                        Object[] objArr = nu3VarA.k;
                        int i = nu3VarA.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            zl3 zl3Var2 = ((i63) objArr[i2]).Q.p;
                            zl3Var2.r = zl3Var2.s;
                            zl3Var2.s = Integer.MAX_VALUE;
                            zl3Var2.D = false;
                            if (zl3Var2.v == g63.l) {
                                zl3Var2.v = g63.m;
                            }
                        }
                        nu3 nu3VarA2 = i63Var.A();
                        Object[] objArr2 = nu3VarA2.k;
                        int i3 = nu3VarA2.m;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((i63) objArr2[i4]).Q.p.H.d = false;
                        }
                        mu3 mu3Var = (mu3) i63Var.n();
                        int i5 = mu3Var.k.m;
                        for (int i6 = 0; i6 < i5; i6++) {
                            i63 i63Var2 = (i63) mu3Var.get(i6);
                            if (i63Var2.P.d.y) {
                                if (tt3Var == null) {
                                    tt3Var = new tt3();
                                }
                                tt3Var.a(i63Var2);
                            }
                            i63Var2.P.d.y = zl3Var.i().y;
                        }
                        zl3Var.i().A0().d();
                        mu3 mu3Var2 = (mu3) i63Var.n();
                        int i7 = mu3Var2.k.m;
                        for (int i8 = 0; i8 < i7; i8++) {
                            i63 i63Var3 = (i63) mu3Var2.get(i8);
                            if (tt3Var != null) {
                                z = true;
                                if (!tt3Var.e(i63Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            i63Var3.P.d.y = z;
                        }
                        nu3 nu3VarA3 = i63Var.A();
                        Object[] objArr3 = nu3VarA3.k;
                        int i9 = nu3VarA3.m;
                        for (int i10 = 0; i10 < i9; i10++) {
                            i63 i63Var4 = (i63) objArr3[i10];
                            m63 m63Var3 = i63Var4.Q;
                            if (m63Var3.p.r != i63Var4.v()) {
                                i63Var.P();
                                i63Var.D();
                                if (i63Var4.v() == Integer.MAX_VALUE) {
                                    if (m63Var3.c || vp2.o(i63Var4)) {
                                        mj3 mj3Var = m63Var3.q;
                                        mj3Var.getClass();
                                        mj3Var.D0(false);
                                    }
                                    m63Var3.p.q0();
                                }
                            }
                        }
                        nu3 nu3VarA4 = i63Var.A();
                        Object[] objArr4 = nu3VarA4.k;
                        int i11 = nu3VarA4.m;
                        for (int i12 = 0; i12 < i11; i12++) {
                            j63 j63Var = ((i63) objArr4[i12]).Q.p.H;
                            j63Var.e = j63Var.d;
                        }
                        break;
                    default:
                        m63 m63Var4 = zl3Var.p;
                        qz3 qz3Var = m63Var4.a().G;
                        tm4 placementScope = qz3Var != null ? qz3Var.z : ((sd) l63.a(m63Var4.a)).getPlacementScope();
                        k82 k82Var = zl3Var.Q;
                        if (k82Var == null) {
                            qz3 qz3VarA = m63Var4.a();
                            long j = zl3Var.R;
                            float f = zl3Var.S;
                            placementScope.e(qz3VarA);
                            qz3VarA.h0(vn2.c(j, qz3VarA.o), f, null);
                        } else {
                            qz3 qz3VarA2 = m63Var4.a();
                            long j2 = zl3Var.R;
                            float f2 = zl3Var.S;
                            placementScope.e(qz3VarA2);
                            qz3VarA2.h0(vn2.c(j2, qz3VarA2.o), f2, k82Var);
                        }
                        break;
                }
                return nm6Var;
            }
        };
        this.N = new z72(this) { // from class: com.aibrowser.runtime.yl3
            public final /* synthetic */ zl3 l;

            {
                this.l = this;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                boolean z;
                byte b3 = b;
                tt3 tt3Var = null;
                nm6 nm6Var = nm6.a;
                zl3 zl3Var = this.l;
                switch (b3) {
                    case 0:
                        zl3Var.p.a().F(zl3Var.L);
                        break;
                    case 1:
                        m63 m63Var2 = zl3Var.p;
                        m63Var2.i = 0;
                        i63 i63Var = m63Var2.a;
                        nu3 nu3VarA = i63Var.A();
                        Object[] objArr = nu3VarA.k;
                        int i = nu3VarA.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            zl3 zl3Var2 = ((i63) objArr[i2]).Q.p;
                            zl3Var2.r = zl3Var2.s;
                            zl3Var2.s = Integer.MAX_VALUE;
                            zl3Var2.D = false;
                            if (zl3Var2.v == g63.l) {
                                zl3Var2.v = g63.m;
                            }
                        }
                        nu3 nu3VarA2 = i63Var.A();
                        Object[] objArr2 = nu3VarA2.k;
                        int i3 = nu3VarA2.m;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((i63) objArr2[i4]).Q.p.H.d = false;
                        }
                        mu3 mu3Var = (mu3) i63Var.n();
                        int i5 = mu3Var.k.m;
                        for (int i6 = 0; i6 < i5; i6++) {
                            i63 i63Var2 = (i63) mu3Var.get(i6);
                            if (i63Var2.P.d.y) {
                                if (tt3Var == null) {
                                    tt3Var = new tt3();
                                }
                                tt3Var.a(i63Var2);
                            }
                            i63Var2.P.d.y = zl3Var.i().y;
                        }
                        zl3Var.i().A0().d();
                        mu3 mu3Var2 = (mu3) i63Var.n();
                        int i7 = mu3Var2.k.m;
                        for (int i8 = 0; i8 < i7; i8++) {
                            i63 i63Var3 = (i63) mu3Var2.get(i8);
                            if (tt3Var != null) {
                                z = true;
                                if (!tt3Var.e(i63Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            i63Var3.P.d.y = z;
                        }
                        nu3 nu3VarA3 = i63Var.A();
                        Object[] objArr3 = nu3VarA3.k;
                        int i9 = nu3VarA3.m;
                        for (int i10 = 0; i10 < i9; i10++) {
                            i63 i63Var4 = (i63) objArr3[i10];
                            m63 m63Var3 = i63Var4.Q;
                            if (m63Var3.p.r != i63Var4.v()) {
                                i63Var.P();
                                i63Var.D();
                                if (i63Var4.v() == Integer.MAX_VALUE) {
                                    if (m63Var3.c || vp2.o(i63Var4)) {
                                        mj3 mj3Var = m63Var3.q;
                                        mj3Var.getClass();
                                        mj3Var.D0(false);
                                    }
                                    m63Var3.p.q0();
                                }
                            }
                        }
                        nu3 nu3VarA4 = i63Var.A();
                        Object[] objArr4 = nu3VarA4.k;
                        int i11 = nu3VarA4.m;
                        for (int i12 = 0; i12 < i11; i12++) {
                            j63 j63Var = ((i63) objArr4[i12]).Q.p.H;
                            j63Var.e = j63Var.d;
                        }
                        break;
                    default:
                        m63 m63Var4 = zl3Var.p;
                        qz3 qz3Var = m63Var4.a().G;
                        tm4 placementScope = qz3Var != null ? qz3Var.z : ((sd) l63.a(m63Var4.a)).getPlacementScope();
                        k82 k82Var = zl3Var.Q;
                        if (k82Var == null) {
                            qz3 qz3VarA = m63Var4.a();
                            long j = zl3Var.R;
                            float f = zl3Var.S;
                            placementScope.e(qz3VarA);
                            qz3VarA.h0(vn2.c(j, qz3VarA.o), f, null);
                        } else {
                            qz3 qz3VarA2 = m63Var4.a();
                            long j2 = zl3Var.R;
                            float f2 = zl3Var.S;
                            placementScope.e(qz3VarA2);
                            qz3VarA2.h0(vn2.c(j2, qz3VarA2.o), f2, k82Var);
                        }
                        break;
                }
                return nm6Var;
            }
        };
        final byte b3 = 2;
        this.T = new z72(this) { // from class: com.aibrowser.runtime.yl3
            public final /* synthetic */ zl3 l;

            {
                this.l = this;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                boolean z;
                byte b4 = b3;
                tt3 tt3Var = null;
                nm6 nm6Var = nm6.a;
                zl3 zl3Var = this.l;
                switch (b4) {
                    case 0:
                        zl3Var.p.a().F(zl3Var.L);
                        break;
                    case 1:
                        m63 m63Var2 = zl3Var.p;
                        m63Var2.i = 0;
                        i63 i63Var = m63Var2.a;
                        nu3 nu3VarA = i63Var.A();
                        Object[] objArr = nu3VarA.k;
                        int i = nu3VarA.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            zl3 zl3Var2 = ((i63) objArr[i2]).Q.p;
                            zl3Var2.r = zl3Var2.s;
                            zl3Var2.s = Integer.MAX_VALUE;
                            zl3Var2.D = false;
                            if (zl3Var2.v == g63.l) {
                                zl3Var2.v = g63.m;
                            }
                        }
                        nu3 nu3VarA2 = i63Var.A();
                        Object[] objArr2 = nu3VarA2.k;
                        int i3 = nu3VarA2.m;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((i63) objArr2[i4]).Q.p.H.d = false;
                        }
                        mu3 mu3Var = (mu3) i63Var.n();
                        int i5 = mu3Var.k.m;
                        for (int i6 = 0; i6 < i5; i6++) {
                            i63 i63Var2 = (i63) mu3Var.get(i6);
                            if (i63Var2.P.d.y) {
                                if (tt3Var == null) {
                                    tt3Var = new tt3();
                                }
                                tt3Var.a(i63Var2);
                            }
                            i63Var2.P.d.y = zl3Var.i().y;
                        }
                        zl3Var.i().A0().d();
                        mu3 mu3Var2 = (mu3) i63Var.n();
                        int i7 = mu3Var2.k.m;
                        for (int i8 = 0; i8 < i7; i8++) {
                            i63 i63Var3 = (i63) mu3Var2.get(i8);
                            if (tt3Var != null) {
                                z = true;
                                if (!tt3Var.e(i63Var3)) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            i63Var3.P.d.y = z;
                        }
                        nu3 nu3VarA3 = i63Var.A();
                        Object[] objArr3 = nu3VarA3.k;
                        int i9 = nu3VarA3.m;
                        for (int i10 = 0; i10 < i9; i10++) {
                            i63 i63Var4 = (i63) objArr3[i10];
                            m63 m63Var3 = i63Var4.Q;
                            if (m63Var3.p.r != i63Var4.v()) {
                                i63Var.P();
                                i63Var.D();
                                if (i63Var4.v() == Integer.MAX_VALUE) {
                                    if (m63Var3.c || vp2.o(i63Var4)) {
                                        mj3 mj3Var = m63Var3.q;
                                        mj3Var.getClass();
                                        mj3Var.D0(false);
                                    }
                                    m63Var3.p.q0();
                                }
                            }
                        }
                        nu3 nu3VarA4 = i63Var.A();
                        Object[] objArr4 = nu3VarA4.k;
                        int i11 = nu3VarA4.m;
                        for (int i12 = 0; i12 < i11; i12++) {
                            j63 j63Var = ((i63) objArr4[i12]).Q.p.H;
                            j63Var.e = j63Var.d;
                        }
                        break;
                    default:
                        m63 m63Var4 = zl3Var.p;
                        qz3 qz3Var = m63Var4.a().G;
                        tm4 placementScope = qz3Var != null ? qz3Var.z : ((sd) l63.a(m63Var4.a)).getPlacementScope();
                        k82 k82Var = zl3Var.Q;
                        if (k82Var == null) {
                            qz3 qz3VarA = m63Var4.a();
                            long j = zl3Var.R;
                            float f = zl3Var.S;
                            placementScope.e(qz3VarA);
                            qz3VarA.h0(vn2.c(j, qz3VarA.o), f, null);
                        } else {
                            qz3 qz3VarA2 = m63Var4.a();
                            long j2 = zl3Var.R;
                            float f2 = zl3Var.S;
                            placementScope.e(qz3VarA2);
                            qz3VarA2.h0(vn2.c(j2, qz3VarA2.o), f2, k82Var);
                        }
                        break;
                }
                return nm6Var;
            }
        };
    }

    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        g63 g63Var;
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        g63 g63Var2 = i63Var.M;
        g63 g63Var3 = g63.m;
        if (g63Var2 == g63Var3) {
            i63Var.e();
        }
        if (vp2.o(i63Var2)) {
            mj3 mj3Var = m63Var.q;
            mj3Var.getClass();
            mj3Var.T0();
            mj3Var.F(j);
        }
        i63 i63VarU = i63Var2.u();
        if (i63VarU != null) {
            m63 m63Var2 = i63VarU.Q;
            if (this.v != g63Var3 && !i63Var2.O) {
                rl2.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iOrdinal = m63Var2.d.ordinal();
            if (iOrdinal == 0) {
                g63Var = g63.k;
            } else {
                if (iOrdinal != 2) {
                    lw.s("Measurable could be only measured from the parent's measure or layout block. Parents state is ", m63Var2.d);
                    return null;
                }
                g63Var = g63.l;
            }
            this.v = g63Var;
        } else {
            this.v = g63Var3;
        }
        y0(j);
        return this;
    }

    @Override // com.aibrowser.runtime.um4, com.aibrowser.runtime.vl3
    public final Object J() {
        return this.B;
    }

    @Override // com.aibrowser.runtime.or3
    public final void L(boolean z) {
        m63 m63Var = this.p;
        if (z != m63Var.a().v) {
            m63Var.a().v = z;
            this.U = true;
        }
    }

    @Override // com.aibrowser.runtime.hb
    public final void N() {
        boolean zY0;
        this.K = true;
        j63 j63Var = this.H;
        j63Var.i();
        boolean z = this.F;
        m63 m63Var = this.p;
        if (z) {
            nu3 nu3VarA = m63Var.a.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                i63 i63Var = (i63) objArr[i2];
                boolean zQ = i63Var.q();
                m63 m63Var2 = i63Var.Q;
                if (zQ && i63Var.r() == g63.k) {
                    zl3 zl3Var = m63Var2.p;
                    tz0 tz0Var = zl3Var.t ? new tz0(zl3Var.n) : null;
                    if (tz0Var != null) {
                        if (i63Var.M == g63.m) {
                            i63Var.e();
                        }
                        zY0 = m63Var2.p.y0(tz0Var.a);
                    } else {
                        zY0 = false;
                    }
                    if (zY0) {
                        i63.W(m63Var.a, false, 7);
                    }
                }
            }
        }
        if (this.G || (!this.w && !i().y && this.F)) {
            this.F = false;
            e63 e63Var = m63Var.d;
            m63Var.d = e63.m;
            m63Var.f(false);
            i63 i63Var2 = m63Var.a;
            s84 snapshotObserver = ((sd) l63.a(i63Var2)).getSnapshotObserver();
            snapshotObserver.a.d(i63Var2, snapshotObserver.e, this.N);
            m63Var.d = e63Var;
            this.G = false;
        }
        if (j63Var.d) {
            j63Var.e = true;
        }
        if (j63Var.b && j63Var.f()) {
            j63Var.h();
        }
        this.K = false;
    }

    @Override // com.aibrowser.runtime.hb
    public final void U() {
        i63.W(this.p.a, false, 7);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        m63 m63Var = this.p;
        if (!vp2.o(m63Var.a)) {
            s0();
            return m63Var.a().V(i);
        }
        mj3 mj3Var = m63Var.q;
        mj3Var.getClass();
        return mj3Var.V(i);
    }

    @Override // com.aibrowser.runtime.um4
    public final int W(cb cbVar) {
        m63 m63Var = this.p;
        i63 i63VarU = m63Var.a.u();
        e63 e63Var = i63VarU != null ? i63VarU.Q.d : null;
        e63 e63Var2 = e63.k;
        j63 j63Var = this.H;
        if (e63Var == e63Var2) {
            j63Var.c = true;
        } else {
            i63 i63VarU2 = m63Var.a.u();
            if ((i63VarU2 != null ? i63VarU2.Q.d : null) == e63.m) {
                j63Var.d = true;
            }
        }
        this.w = true;
        int iW = m63Var.a().W(cbVar);
        this.w = false;
        return iW;
    }

    @Override // com.aibrowser.runtime.um4
    public final int a0() {
        return this.p.a().a0();
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        m63 m63Var = this.p;
        if (!vp2.o(m63Var.a)) {
            s0();
            return m63Var.a().b(i);
        }
        mj3 mj3Var = m63Var.q;
        mj3Var.getClass();
        return mj3Var.b(i);
    }

    @Override // com.aibrowser.runtime.um4
    public final int b0() {
        return this.p.a().b0();
    }

    @Override // com.aibrowser.runtime.hb
    public final gb c() {
        return this.H;
    }

    @Override // com.aibrowser.runtime.hb
    public final void d(f0 f0Var) {
        nu3 nu3VarA = this.p.a.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            f0Var.A(((i63) objArr[i2]).Q.p);
        }
    }

    @Override // com.aibrowser.runtime.um4
    public final void h0(long j, float f, k82 k82Var) throws Throwable {
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        try {
            this.D = true;
            if (!vn2.a(j, this.x) || k82Var != this.y || this.U) {
                if (m63Var.k || m63Var.j || this.U) {
                    this.F = true;
                    this.U = false;
                }
            }
            mj3 mj3Var = m63Var.q;
            if (mj3Var != null) {
                mj3Var.H0();
            }
            mj3 mj3Var2 = m63Var.q;
            if (mj3Var2 != null && mj3Var2.t0()) {
                qz3 qz3Var = m63Var.a().G;
                tm4 placementScope = qz3Var != null ? qz3Var.z : ((sd) l63.a(i63Var2)).getPlacementScope();
                mj3 mj3Var3 = m63Var.q;
                mj3Var3.getClass();
                i63 i63VarU = i63Var2.u();
                if (i63VarU != null) {
                    i63VarU.Q.h = 0;
                }
                mj3Var3.U0();
                tm4.f(placementScope, mj3Var3, (int) (j >> 32), (int) (4294967295L & j));
            }
            mj3 mj3Var4 = m63Var.q;
            if (mj3Var4 != null && !mj3Var4.x0()) {
                rl2.b("Error: Placement happened before lookahead.");
            }
            x0(j, f, k82Var);
        } catch (Throwable th) {
            i63Var.Z(th);
            throw null;
        }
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
        return m63Var.p;
    }

    public final List n0() {
        m63 m63Var = this.p;
        m63Var.a.g0();
        boolean z = this.J;
        nu3 nu3Var = this.I;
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
                nu3Var.b(i63Var2.Q.p);
            } else {
                zl3 zl3Var = i63Var2.Q.p;
                Object[] objArr2 = nu3Var.k;
                Object obj = objArr2[i2];
                objArr2[i2] = zl3Var;
            }
        }
        nu3Var.l(((mu3) i63Var.n()).k.m, nu3Var.m);
        this.J = false;
        return nu3Var.f();
    }

    public final void p0() {
        boolean z = this.C;
        this.C = true;
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        jz3 jz3Var = i63Var.P;
        if (!z) {
            jz3Var.c.k1();
            ((sd) l63.a(i63Var)).getRectManager().g(m63Var.a);
            if (i63Var.q()) {
                i63.W(i63Var, true, 6);
            } else if (i63Var.Q.e) {
                i63.U(i63Var, true, 6);
            }
        }
        qz3 qz3Var = jz3Var.c.F;
        for (qz3 qz3Var2 = jz3Var.d; !qp2.o(qz3Var2, qz3Var) && qz3Var2 != null; qz3Var2 = qz3Var2.F) {
            if (qz3Var2.c0) {
                qz3Var2.g1();
            }
        }
        nu3 nu3VarA = i63Var.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var2 = (i63) objArr[i2];
            if (i63Var2.v() != Integer.MAX_VALUE) {
                i63Var2.Q.p.p0();
                i63.X(i63Var2);
            }
        }
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        m63 m63Var = this.p;
        if (!vp2.o(m63Var.a)) {
            s0();
            return m63Var.a().q(i);
        }
        mj3 mj3Var = m63Var.q;
        mj3Var.getClass();
        return mj3Var.q(i);
    }

    public final void q0() {
        if (this.C) {
            this.C = false;
            m63 m63Var = this.p;
            i63 i63Var = m63Var.a;
            i63 i63Var2 = m63Var.a;
            ((sd) l63.a(i63Var)).getRectManager().h(i63Var2);
            jz3 jz3Var = i63Var2.P;
            qz3 qz3Var = jz3Var.c.F;
            for (qz3 qz3Var2 = jz3Var.d; !qp2.o(qz3Var2, qz3Var) && qz3Var2 != null; qz3Var2 = qz3Var2.F) {
                qz3Var2.m1();
                qz3Var2.r1();
            }
            nu3 nu3VarA = i63Var2.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                ((i63) objArr[i2]).Q.p.q0();
            }
        }
    }

    @Override // com.aibrowser.runtime.hb
    public final int r() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.hb
    public final void requestLayout() {
        this.p.a.V(false);
    }

    public final void s0() {
        g63 g63Var;
        m63 m63Var = this.p;
        i63.W(m63Var.a, false, 7);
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

    public final void t0() {
        this.P = true;
        m63 m63Var = this.p;
        i63 i63VarU = m63Var.a.u();
        float f = i().Q;
        i63 i63Var = m63Var.a;
        jz3 jz3Var = i63Var.P;
        qz3 qz3Var = jz3Var.d;
        am2 am2Var = jz3Var.c;
        while (qz3Var != am2Var) {
            qz3Var.getClass();
            b63 b63Var = (b63) qz3Var;
            f += b63Var.Q;
            qz3Var = b63Var.F;
        }
        if (f != this.O) {
            this.O = f;
            if (i63VarU != null) {
                i63VarU.P();
            }
            if (i63VarU != null) {
                i63VarU.D();
            }
        }
        if (!i().y) {
            boolean z = this.C;
            if (!z || this.H.e()) {
                p0();
            }
            if (z) {
                i63Var.P.c.k1();
            } else {
                if (i63VarU != null) {
                    i63VarU.D();
                }
                if (this.q && i63VarU != null) {
                    i63VarU.V(false);
                }
            }
        }
        if (i63VarU != null) {
            m63 m63Var2 = i63VarU.Q;
            if (!this.q && m63Var2.d == e63.m) {
                if (this.s != Integer.MAX_VALUE) {
                    rl2.b("Place was called on a node which was placed already");
                }
                int i = m63Var2.i;
                this.s = i;
                m63Var2.i = i + 1;
            }
        } else {
            this.s = 0;
        }
        N();
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        m63 m63Var = this.p;
        if (!vp2.o(m63Var.a)) {
            s0();
            return m63Var.a().w(i);
        }
        mj3 mj3Var = m63Var.q;
        mj3Var.getClass();
        return mj3Var.w(i);
    }

    public final void x0(long j, float f, k82 k82Var) {
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        if (i63Var.a0) {
            rl2.a("place is called on a deactivated node");
        }
        m63Var.d = e63.m;
        this.x = j;
        this.z = f;
        this.y = k82Var;
        this.P = false;
        q84 q84VarA = l63.a(i63Var2);
        if (this.F || !this.C) {
            this.H.g = false;
            m63Var.e(false);
            this.Q = k82Var;
            this.R = j;
            this.S = f;
            s84 snapshotObserver = ((sd) q84VarA).getSnapshotObserver();
            snapshotObserver.a.d(i63Var2, snapshotObserver.f, this.T);
        } else {
            qz3 qz3VarA = m63Var.a();
            qz3VarA.p1(vn2.c(j, qz3VarA.o), f, k82Var);
            t0();
        }
        m63Var.d = e63.o;
        if (m63Var.a().y && (m63Var.k || m63Var.j)) {
            requestLayout();
        }
        this.u = true;
    }

    public final boolean y0(long j) {
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        try {
            if (i63Var.a0) {
                rl2.a("measure is called on a deactivated node");
            }
            q84 q84VarA = l63.a(i63Var2);
            i63 i63VarU = i63Var2.u();
            boolean z = true;
            i63Var2.O = i63Var2.O || (i63VarU != null && i63VarU.O);
            if (!i63Var2.q() && tz0.b(this.n, j)) {
                ((sd) q84VarA).g(i63Var2, false);
                i63Var2.Y();
                return false;
            }
            this.H.f = false;
            nu3 nu3VarA = i63Var2.A();
            Object[] objArr = nu3VarA.k;
            int i = nu3VarA.m;
            for (int i2 = 0; i2 < i; i2++) {
                ((i63) objArr[i2]).Q.p.H.c = false;
            }
            this.t = true;
            long j2 = m63Var.a().m;
            k0(j);
            e63 e63Var = m63Var.d;
            e63 e63Var2 = e63.o;
            if (e63Var != e63Var2) {
                rl2.b("layout state is not idle before measure starts");
            }
            this.L = j;
            e63 e63Var3 = e63.k;
            m63Var.d = e63Var3;
            this.E = false;
            s84 snapshotObserver = ((sd) l63.a(i63Var2)).getSnapshotObserver();
            snapshotObserver.a.d(i63Var2, snapshotObserver.c, this.M);
            if (m63Var.d == e63Var3) {
                this.F = true;
                this.G = true;
                m63Var.d = e63Var2;
            }
            if (eo2.a(m63Var.a().m, j2) && m63Var.a().k == this.k && m63Var.a().l == this.l) {
                z = false;
            }
            j0((((long) m63Var.a().l) & 4294967295L) | (((long) m63Var.a().k) << 32));
            return z;
        } catch (Throwable th) {
            i63Var.Z(th);
            throw null;
        }
    }

    public final void z0() {
        m63 m63Var = this.p;
        i63 i63Var = m63Var.a;
        i63 i63Var2 = m63Var.a;
        if (!i63Var.J() || m63Var.l <= 0) {
            return;
        }
        m63 m63Var2 = i63Var2.Q;
        if ((m63Var2.j || m63Var2.k) && !m63Var2.p.F) {
            i63Var2.V(false);
        }
        nu3 nu3VarA = i63Var2.A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((i63) objArr[i2]).Q.p.z0();
        }
    }
}
