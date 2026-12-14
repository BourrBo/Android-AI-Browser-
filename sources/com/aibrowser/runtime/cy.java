package com.aibrowser.runtime;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cy extends dh4 implements w35 {
    public static final w1 D = new w1((byte) 27);
    public final xy5 A;
    public final xy5 B;
    public final mz4 C;
    public g50 r;
    public boolean s;
    public bt2 t;
    public d31 v;
    public fy y;
    public vx z;
    public final hi4 p = ip2.A(null);
    public float q = 1.0f;
    public long u = 9205357640488583168L;
    public k82 w = D;
    public s01 x = r01.b;

    public cy(vx vxVar) {
        this.z = vxVar;
        this.A = rl3.m(vxVar);
        xy5 xy5VarM = rl3.m(wx.a);
        this.B = xy5VarM;
        this.C = qp2.q(xy5VarM);
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean a(float f) {
        this.q = f;
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean b(g50 g50Var) {
        this.r = g50Var;
        return true;
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
        bt2 bt2Var = this.t;
        if (bt2Var != null) {
            bt2Var.a(null);
        }
        this.t = null;
        Object objJ = j();
        w35 w35Var = objJ instanceof w35 ? (w35) objJ : null;
        if (w35Var != null) {
            w35Var.c();
        }
        this.s = false;
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
        bt2 bt2Var = this.t;
        if (bt2Var != null) {
            bt2Var.a(null);
        }
        this.t = null;
        Object objJ = j();
        w35 w35Var = objJ instanceof w35 ? (w35) objJ : null;
        if (w35Var != null) {
            w35Var.e();
        }
        this.s = false;
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objJ = j();
            w35 w35Var = objJ instanceof w35 ? (w35) objJ : null;
            if (w35Var != null) {
                w35Var.f();
            }
            k();
            this.s = true;
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.aibrowser.runtime.dh4
    public final long h() {
        dh4 dh4VarJ = j();
        if (dh4VarJ != null) {
            return dh4VarJ.h();
        }
        return 9205357640488583168L;
    }

    @Override // com.aibrowser.runtime.dh4
    public final void i(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        long jH = rl0Var.h();
        if (!kt5.a(this.u, jH)) {
            this.u = jH;
        }
        dh4 dh4VarJ = j();
        if (dh4VarJ != null) {
            dh4VarJ.g(k63Var, rl0Var.h(), this.q, this.r);
        }
    }

    public final dh4 j() {
        return (dh4) this.p.getValue();
    }

    public final void k() {
        vx vxVar = this.z;
        if (vxVar == null) {
            return;
        }
        d31 d31Var = this.v;
        if (d31Var == null) {
            qp2.m0("scope");
            throw null;
        }
        b0 b0Var = new b0(this, vxVar, null, (byte) 2);
        u21 u21VarW = d31Var.w();
        int i = zo6.b;
        s21 s21VarB0 = u21VarW.b0(hq3.m);
        w21 w21Var = s21VarB0 instanceof w21 ? (w21) s21VarB0 : null;
        g31 g31Var = g31.n;
        vx5 vx5VarT = (w21Var == null || w21Var.equals(ui1.b)) ? qp2.T(d31Var, ui1.b, g31Var, b0Var) : qp2.T(qp2.j(new xb1(d31Var.w())), new yb1(w21Var), g31Var, b0Var);
        bt2 bt2Var = this.t;
        if (bt2Var != null) {
            bt2Var.a(null);
        }
        this.t = vx5VarT;
    }

    public final void l(vx vxVar) {
        if (qp2.o(this.z, vxVar)) {
            return;
        }
        this.z = vxVar;
        if (vxVar == null) {
            bt2 bt2Var = this.t;
            if (bt2Var != null) {
                bt2Var.a(null);
            }
            this.t = null;
        } else if (this.s) {
            k();
        }
        if (vxVar != null) {
            this.A.j(null, vxVar);
        }
    }

    public final yi2 m(yi2 yi2Var, boolean z) {
        vi2 vi2VarA = yi2.a(yi2Var);
        vi2VarA.d = new eh0(yi2Var, this, (byte) 15);
        xi2 xi2Var = yi2Var.s;
        if (xi2Var.d == null) {
            vi2VarA.i = st5.g;
        }
        if (xi2Var.e == null) {
            s01 s01Var = this.x;
            int i = zo6.b;
            vi2VarA.j = (qp2.o(s01Var, r01.b) || qp2.o(s01Var, r01.d)) ? dd5.l : dd5.k;
        }
        if (xi2Var.f == null) {
            vi2VarA.k = rr4.l;
        }
        if (z) {
            iq1 iq1Var = iq1.k;
            vi2VarA.f = iq1Var;
            vi2VarA.g = iq1Var;
            vi2VarA.h = iq1Var;
        }
        return vi2VarA.a();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public final void n(ay ayVar) {
        cj2 cj2Var;
        dh4 dh4VarA;
        Object objA;
        w35 w35Var;
        w35 w35Var2;
        xy5 xy5Var = this.B;
        ay ayVar2 = (ay) xy5Var.getValue();
        ay ayVar3 = (ay) this.w.A(ayVar);
        xy5Var.i(ayVar3);
        s01 s01Var = this.x;
        if (!(ayVar3 instanceof zx)) {
            if (ayVar3 instanceof xx) {
                cj2Var = ((xx) ayVar3).b;
            } else {
                dh4VarA = null;
            }
            if (dh4VarA == null) {
                dh4VarA = ayVar3.a();
            }
            this.p.setValue(dh4VarA);
            if (ayVar2.a() != ayVar3.a()) {
                objA = ayVar2.a();
                if (objA instanceof w35) {
                    w35Var = (w35) objA;
                } else {
                    w35Var = null;
                }
                if (w35Var != null) {
                    w35Var.e();
                }
                Object objA2 = ayVar3.a();
                w35Var2 = objA2 instanceof w35 ? (w35) objA2 : null;
                if (w35Var2 != null) {
                    w35Var2.f();
                }
            }
        }
        cj2Var = ((zx) ayVar3).b;
        og6 og6VarA = ((jg6) ji8.a(cj2Var.k(), bj2.a)).a(dg7.a, cj2Var);
        if (og6VarA instanceof u31) {
            dh4 dh4VarA2 = ayVar2.a();
            if (!(ayVar2 instanceof yx)) {
                dh4VarA2 = null;
            }
            dh4 dh4VarA3 = ayVar3.a();
            zs8 zs8Var = un1.l;
            dh4VarA = new s31(dh4VarA2, dh4VarA3, s01Var, mg8.d(((u31) og6VarA).c, yn1.MILLISECONDS), ((cj2Var instanceof t16) && ((t16) cj2Var).g) ? false : true, ((Boolean) ji8.a(cj2Var.k(), bn7.b)).booleanValue());
        } else {
            dh4VarA = null;
        }
        if (dh4VarA == null) {
            dh4VarA = ayVar3.a();
        }
        this.p.setValue(dh4VarA);
        if (ayVar2.a() != ayVar3.a()) {
            objA = ayVar2.a();
            if (objA instanceof w35) {
                w35Var = (w35) objA;
            } else {
                w35Var = null;
            }
            if (w35Var != null) {
                w35Var.e();
            }
            Object objA3 = ayVar3.a();
            if (objA3 instanceof w35) {
            }
            if (w35Var2 != null) {
                w35Var2.f();
            }
        }
    }
}
