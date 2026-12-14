package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class i63 implements mw0, r84, xw0 {
    public static final t95 b0 = new t95("Undefined intrinsics block and it is required", 1);
    public static final xx0 c0 = new xx0(23);
    public static final d63 d0 = new d63();
    public static final vh e0 = new vh(4);
    public boolean A;
    public boolean B;
    public hm5 C;
    public boolean D;
    public final nu3 E;
    public boolean F;
    public am3 G;
    public gm2 H;
    public wc1 I;
    public p53 J;
    public as6 K;
    public wx0 L;
    public g63 M;
    public g63 N;
    public boolean O;
    public final jz3 P;
    public final m63 Q;
    public x63 R;
    public qz3 S;
    public boolean T;
    public lq3 U;
    public lq3 V;
    public xj W;
    public yj X;
    public boolean Y;
    public int Z;
    public boolean a0;
    public final boolean k;
    public int l;
    public boolean m;
    public long n;
    public boolean o;
    public boolean p;
    public int q;
    public i63 r;
    public int s;
    public final gm2 t;
    public nu3 u;
    public boolean v;
    public i63 w;
    public q84 x;
    public bs6 y;
    public int z;

    public i63(boolean z, int i) {
        this.k = z;
        this.l = i;
        this.n = 9223372034707292159L;
        this.o = true;
        this.p = true;
        this.q = -4;
        this.t = new gm2(new nu3(0, new i63[16]), new ai(this, (byte) 13));
        this.E = new nu3(0, new i63[16]);
        this.F = true;
        this.G = b0;
        this.I = l63.a;
        this.J = p53.k;
        this.K = d0;
        wx0.d.getClass();
        this.L = vx0.b;
        g63 g63Var = g63.m;
        this.M = g63Var;
        this.N = g63Var;
        this.P = new jz3(this);
        this.Q = new m63(this);
        this.T = true;
        this.U = iq3.k;
    }

    public static void U(i63 i63Var, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (i63Var.r == null) {
            rl2.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        q84 q84Var = i63Var.x;
        if (q84Var == null || i63Var.A || i63Var.k) {
            return;
        }
        ((sd) q84Var).w(i63Var, true, z, z2);
        if (z3) {
            mj3 mj3Var = i63Var.Q.q;
            mj3Var.getClass();
            mj3Var.y0(z);
        }
    }

    public static void W(i63 i63Var, boolean z, int i) {
        q84 q84Var;
        i63 i63VarU;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (i63Var.A || i63Var.k || (q84Var = i63Var.x) == null) {
            return;
        }
        ((sd) q84Var).w(i63Var, false, z, z2);
        if (z3) {
            m63 m63Var = i63Var.Q.p.p;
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
                W(i63VarU2, z, 6);
            } else if (iOrdinal == 1) {
                i63VarU2.V(z);
            } else {
                lw.r("Intrinsics isn't used by the parent");
            }
        }
    }

    public static void X(i63 i63Var) {
        int i = h63.a[i63Var.Q.d.ordinal()];
        m63 m63Var = i63Var.Q;
        if (i != 1) {
            lw.s("Unexpected state ", m63Var.d);
            return;
        }
        if (m63Var.e) {
            U(i63Var, true, 6);
            return;
        }
        if (m63Var.f) {
            i63Var.T(true);
        }
        if (i63Var.q()) {
            W(i63Var, true, 6);
        } else if (i63Var.p()) {
            i63Var.V(true);
        }
    }

    private final String j(i63 i63Var) {
        String strG = g(0);
        i63 i63Var2 = i63Var.w;
        return "Cannot insert " + i63Var + " because it already has a parent or an owner. This tree: " + strG + " Other tree: " + (i63Var2 != null ? i63Var2.g(0) : null);
    }

    public final nu3 A() {
        g0();
        if (this.s == 0) {
            return (nu3) this.t.k;
        }
        nu3 nu3Var = this.u;
        nu3Var.getClass();
        return nu3Var;
    }

    public final void B(long j, gf2 gf2Var, int i, boolean z) {
        jz3 jz3Var = this.P;
        qz3 qz3Var = jz3Var.d;
        tc3 tc3Var = qz3.e0;
        jz3Var.d.e1(qz3.j0, qz3Var.V0(j), gf2Var, i, z);
    }

    public final void C(int i, i63 i63Var) {
        if (i63Var.w != null && i63Var.x != null) {
            rl2.b(j(i63Var));
        }
        i63Var.w = this;
        gm2 gm2Var = this.t;
        ((nu3) gm2Var.k).a(i, i63Var);
        ((ai) gm2Var.l).a();
        P();
        if (i63Var.k) {
            this.s++;
        }
        H();
        q84 q84Var = this.x;
        if (q84Var != null) {
            i63Var.b(q84Var);
        }
        if (i63Var.Q.l > 0) {
            m63 m63Var = this.Q;
            m63Var.c(m63Var.l + 1);
        }
        if (i63Var.Z > 0) {
            b0(this.Z + 1);
        }
    }

    public final void D() {
        if (this.T) {
            jz3 jz3Var = this.P;
            qz3 qz3Var = jz3Var.c;
            qz3 qz3Var2 = jz3Var.d.G;
            this.S = null;
            while (!qp2.o(qz3Var, qz3Var2)) {
                if ((qz3Var != null ? qz3Var.d0 : null) != null) {
                    this.S = qz3Var;
                    break;
                }
                qz3Var = qz3Var != null ? qz3Var.G : null;
            }
            this.T = false;
        }
        qz3 qz3Var3 = this.S;
        if (qz3Var3 != null && qz3Var3.d0 == null) {
            rl2.c("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
            lw.m();
            return;
        }
        if (qz3Var3 != null) {
            qz3Var3.g1();
            return;
        }
        i63 i63VarU = u();
        if (i63VarU != null) {
            i63VarU.D();
            return;
        }
        q84 q84Var = this.x;
        if (q84Var != null) {
            ((sd) q84Var).invalidate();
        }
    }

    public final void E() {
        jz3 jz3Var = this.P;
        qz3 qz3Var = jz3Var.d;
        am2 am2Var = jz3Var.c;
        while (qz3Var != am2Var) {
            qz3Var.getClass();
            b63 b63Var = (b63) qz3Var;
            n84 n84Var = b63Var.d0;
            if (n84Var != null) {
                ((vc2) n84Var).c();
            }
            qz3Var = b63Var.F;
        }
        n84 n84Var2 = am2Var.d0;
        if (n84Var2 != null) {
            ((vc2) n84Var2).c();
        }
    }

    public final void F() {
        if (this.k) {
            i63 i63VarU = u();
            if (i63VarU != null) {
                i63VarU.F();
                return;
            }
            return;
        }
        if (this.r != null) {
            U(this, false, 7);
        } else {
            W(this, false, 7);
        }
    }

    public final void G() {
        if (this.D) {
            return;
        }
        if (this.P.b.p != null || this.V != null) {
            this.B = true;
            return;
        }
        hm5 hm5Var = this.C;
        this.D = true;
        m15 m15Var = new m15();
        m15Var.k = new hm5();
        s84 snapshotObserver = ((sd) l63.a(this)).getSnapshotObserver();
        bl blVar = new bl((Object) this, (Object) m15Var, (byte) 7);
        snapshotObserver.a.d(this, snapshotObserver.d, blVar);
        this.D = false;
        this.C = (hm5) m15Var.k;
        this.B = false;
        sd sdVar = (sd) l63.a(this);
        sdVar.getSemanticsOwner().b(this, hm5Var);
        sdVar.y();
    }

    public final void H() {
        i63 i63Var;
        if (this.s > 0) {
            this.v = true;
        }
        if (!this.k || (i63Var = this.w) == null) {
            return;
        }
        i63Var.H();
    }

    public final boolean I() {
        return this.x != null;
    }

    public final boolean J() {
        return this.Q.p.C;
    }

    public final Boolean K() {
        mj3 mj3Var = this.Q.q;
        if (mj3Var != null) {
            return Boolean.valueOf(mj3Var.A0());
        }
        return null;
    }

    public final void L() {
        if (this.M == g63.m) {
            f();
        }
        mj3 mj3Var = this.Q.q;
        mj3Var.getClass();
        mj3Var.R0();
    }

    public final void M(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            gm2 gm2Var = this.t;
            nu3 nu3Var = (nu3) gm2Var.k;
            ai aiVar = (ai) gm2Var.l;
            Object objK = nu3Var.k(i5);
            aiVar.a();
            ((nu3) gm2Var.k).a(i6, (i63) objK);
            aiVar.a();
        }
        P();
        H();
        F();
    }

    public final void N(i63 i63Var) {
        if (i63Var.Q.l > 0) {
            m63 m63Var = this.Q;
            m63Var.c(m63Var.l - 1);
        }
        if (this.x != null) {
            i63Var.h();
        }
        i63Var.w = null;
        if (i63Var.Z > 0) {
            b0(this.Z - 1);
        }
        i63Var.P.d.G = null;
        if (i63Var.k) {
            this.s--;
            nu3 nu3Var = (nu3) i63Var.t.k;
            Object[] objArr = nu3Var.k;
            int i = nu3Var.m;
            for (int i2 = 0; i2 < i; i2++) {
                ((i63) objArr[i2]).P.d.G = null;
            }
        }
        H();
        P();
    }

    public final void O(qz3 qz3Var) {
        q84 q84Var = this.x;
        e15 rectManager = q84Var != null ? ((sd) q84Var).getRectManager() : null;
        m63 m63Var = this.Q;
        boolean z = m63Var.d != e63.o || q() || p();
        if (this.q != -4 && rectManager != null) {
            if (qz3Var == this.P.d) {
                this.p = true;
                if (!z) {
                    rectManager.g(this);
                }
            } else {
                this.o = true;
                nu3 nu3VarA = A();
                Object[] objArr = nu3VarA.k;
                int i = nu3VarA.m;
                for (int i2 = 0; i2 < i; i2++) {
                    i63 i63Var = (i63) objArr[i2];
                    i63Var.p = true;
                    if (!z) {
                        rectManager.g(i63Var);
                    }
                }
                if (this.q != -4) {
                    rectManager.f = true;
                    int iD = rectManager.d(this);
                    long[] jArr = (long[]) rectManager.c.b;
                    int i3 = iD + 2;
                    long j = jArr[i3];
                    jArr[i3] = j | (((j >> 63) & 1) << 60);
                }
                rectManager.j();
            }
        }
        m63Var.p.z0();
    }

    public final void P() {
        if (!this.k) {
            this.F = true;
            return;
        }
        i63 i63VarU = u();
        if (i63VarU != null) {
            i63VarU.P();
        }
    }

    public final void Q() {
        gm2 gm2Var = this.t;
        int i = ((nu3) gm2Var.k).m;
        while (true) {
            i--;
            nu3 nu3Var = (nu3) gm2Var.k;
            if (-1 >= i) {
                nu3Var.g();
                ((ai) gm2Var.l).a();
                return;
            }
            N((i63) nu3Var.k[i]);
        }
    }

    public final void R(int i, int i2) {
        if (i2 < 0) {
            rl2.a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            gm2 gm2Var = this.t;
            N((i63) ((nu3) gm2Var.k).k[i3]);
            Object objK = ((nu3) gm2Var.k).k(i3);
            ((ai) gm2Var.l).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void S() {
        i63 i63VarU;
        if (this.M == g63.m) {
            f();
        }
        zl3 zl3Var = this.Q.p;
        m63 m63Var = zl3Var.p;
        try {
            zl3Var.q = true;
            if (!zl3Var.u) {
                rl2.b("replace called on unplaced item");
            }
            boolean z = zl3Var.C;
            zl3Var.x0(zl3Var.x, zl3Var.z, zl3Var.y);
            if (z && !zl3Var.P && (i63VarU = m63Var.a.u()) != null) {
                i63VarU.V(false);
            }
            zl3Var.q = false;
        } catch (Throwable th) {
            try {
                m63Var.a.Z(th);
                throw null;
            } catch (Throwable th2) {
                zl3Var.q = false;
                throw th2;
            }
        }
    }

    public final void T(boolean z) {
        q84 q84Var;
        if (this.k || (q84Var = this.x) == null) {
            return;
        }
        ((sd) q84Var).x(this, true, z);
    }

    public final void V(boolean z) {
        q84 q84Var;
        if (this.k || (q84Var = this.x) == null) {
            return;
        }
        ((sd) q84Var).x(this, false, z);
    }

    public final void Y() {
        nu3 nu3VarA = A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var = (i63) objArr[i2];
            g63 g63Var = i63Var.N;
            i63Var.M = g63Var;
            if (g63Var != g63.m) {
                i63Var.Y();
            }
        }
    }

    public final void Z(Throwable th) throws Throwable {
        wx0 wx0Var = this.L;
        zn1 zn1VarA = sx0.a();
        zl4 zl4Var = (zl4) wx0Var;
        zl4Var.getClass();
        rx0 rx0Var = (rx0) qp2.g0(zl4Var, zn1VarA);
        if (rx0Var == null) {
            throw th;
        }
        jd8.b(th, new f8(rx0Var, this, (byte) 20));
        throw th;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5801. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void a(com.aibrowser.runtime.lq3 r23) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.i63.a(com.aibrowser.runtime.lq3):void");
    }

    public final void a0(wc1 wc1Var) {
        if (qp2.o(this.I, wc1Var)) {
            return;
        }
        this.I = wc1Var;
        F();
        i63 i63VarU = u();
        if (i63VarU != null) {
            i63VarU.D();
        } else {
            q84 q84Var = this.x;
            if (q84Var != null) {
                ((sd) q84Var).invalidate();
            }
        }
        E();
        for (kq3 kq3Var = this.P.f; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.f();
        }
    }

    public final void b(q84 q84Var) {
        i63 i63Var;
        hm5 hm5VarW;
        if (this.x != null) {
            rl2.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        i63 i63Var2 = this.w;
        if (i63Var2 != null && !qp2.o(i63Var2.x, q84Var)) {
            i63 i63VarU = u();
            q84 q84Var2 = i63VarU != null ? i63VarU.x : null;
            String strG = g(0);
            i63 i63Var3 = this.w;
            rl2.b("Attaching to a different owner(" + q84Var + ") than the parent's owner(" + q84Var2 + "). This tree: " + strG + " Parent tree: " + (i63Var3 != null ? i63Var3.g(0) : null));
        }
        i63 i63VarU2 = u();
        m63 m63Var = this.Q;
        if (i63VarU2 == null) {
            m63Var.p.C = true;
            ((sd) q84Var).getRectManager().g(this);
            mj3 mj3Var = m63Var.q;
            if (mj3Var != null) {
                mj3Var.I0();
            }
        }
        jz3 jz3Var = this.P;
        jz3Var.d.G = i63VarU2 != null ? i63VarU2.P.c : null;
        this.x = q84Var;
        this.z = (i63VarU2 != null ? i63VarU2.z : -1) + 1;
        lq3 lq3Var = this.V;
        if (lq3Var != null) {
            a(lq3Var);
        }
        this.V = null;
        ((sd) q84Var).m13getLayoutNodes().h(this.l, this);
        i63 i63Var4 = this.w;
        if (i63Var4 == null || (i63Var = i63Var4.r) == null) {
            i63Var = this.r;
        }
        c0(i63Var);
        if (this.r == null && jz3Var.c(512)) {
            c0(this);
        }
        if (!this.a0) {
            for (kq3 kq3Var = jz3Var.f; kq3Var != null; kq3Var = kq3Var.p) {
                kq3Var.U0();
            }
        }
        nu3 nu3Var = (nu3) this.t.k;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((i63) objArr[i2]).b(q84Var);
        }
        if (!this.a0) {
            jz3Var.e();
        }
        F();
        if (i63VarU2 != null) {
            i63VarU2.F();
        }
        xj xjVar = this.W;
        if (xjVar != null) {
            xjVar.A(q84Var);
        }
        m63Var.i();
        if (!this.a0 && jz3Var.c(8)) {
            G();
        }
        qc qcVarM10getAutofillManager = ((sd) q84Var).getAutofillManager();
        if (qcVarM10getAutofillManager == null || (hm5VarW = w()) == null || !hm5VarW.k.b(rm5.r)) {
            return;
        }
        qcVarM10getAutofillManager.r.a(this.l);
        qcVarM10getAutofillManager.k.F(qcVarM10getAutofillManager.m, this.l, true);
    }

    public final void b0(int i) {
        i63 i63VarU;
        i63 i63VarU2;
        int i2 = this.Z;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (i63VarU2 = u()) != null) {
                i63VarU2.b0(i63VarU2.Z + 1);
            }
            if (i == 0 && this.Z > 0 && (i63VarU = u()) != null) {
                i63VarU.b0(i63VarU.Z - 1);
            }
            this.Z = i;
        }
    }

    @Override // com.aibrowser.runtime.mw0
    public final void c() {
        bs6 bs6Var = this.y;
        if (bs6Var != null) {
            bs6Var.c();
        }
        x63 x63Var = this.R;
        if (x63Var != null) {
            x63Var.c();
        }
        jz3 jz3Var = this.P;
        qz3 qz3Var = jz3Var.c.F;
        for (qz3 qz3Var2 = jz3Var.d; !qp2.o(qz3Var2, qz3Var) && qz3Var2 != null; qz3Var2 = qz3Var2.F) {
            qz3Var2.l1();
        }
    }

    public final void c0(i63 i63Var) {
        if (qp2.o(i63Var, this.r)) {
            return;
        }
        this.r = i63Var;
        m63 m63Var = this.Q;
        if (i63Var != null) {
            if (m63Var.q == null) {
                m63Var.q = new mj3(m63Var);
            }
            jz3 jz3Var = this.P;
            qz3 qz3Var = jz3Var.c.F;
            for (qz3 qz3Var2 = jz3Var.d; !qp2.o(qz3Var2, qz3Var) && qz3Var2 != null; qz3Var2 = qz3Var2.F) {
                qz3Var2.T0();
            }
        } else {
            m63Var.q = null;
            m63Var.f = false;
            m63Var.e = false;
        }
        F();
    }

    @Override // com.aibrowser.runtime.mw0
    public final void d() {
        qc qcVarM10getAutofillManager;
        bs6 bs6Var = this.y;
        if (bs6Var != null) {
            bs6Var.d();
        }
        x63 x63Var = this.R;
        if (x63Var != null) {
            x63Var.i(true);
        }
        this.a0 = true;
        kq3 kq3Var = this.P.e;
        for (kq3 kq3Var2 = kq3Var; kq3Var2 != null; kq3Var2 = kq3Var2.o) {
            if (kq3Var2.x) {
                kq3Var2.Z0();
            }
        }
        for (kq3 kq3Var3 = kq3Var; kq3Var3 != null; kq3Var3 = kq3Var3.o) {
            if (kq3Var3.x) {
                kq3Var3.b1();
            }
        }
        while (kq3Var != null) {
            if (kq3Var.x) {
                kq3Var.V0();
            }
            kq3Var = kq3Var.o;
        }
        if (I()) {
            this.C = null;
            this.B = false;
        }
        q84 q84Var = this.x;
        if (q84Var == null || (qcVarM10getAutofillManager = ((sd) q84Var).getAutofillManager()) == null || !qcVarM10getAutofillManager.r.e(this.l)) {
            return;
        }
        qcVarM10getAutofillManager.k.F(qcVarM10getAutofillManager.m, this.l, false);
    }

    public final void d0(am3 am3Var) {
        if (qp2.o(this.G, am3Var)) {
            return;
        }
        this.G = am3Var;
        gm2 gm2Var = this.H;
        if (gm2Var != null) {
            ((hi4) gm2Var.l).setValue(am3Var);
        }
        F();
    }

    public final void e() {
        this.N = this.M;
        g63 g63Var = g63.m;
        this.M = g63Var;
        nu3 nu3VarA = A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var = (i63) objArr[i2];
            if (i63Var.M != g63Var) {
                i63Var.e();
            }
        }
    }

    public final void e0(lq3 lq3Var) {
        if (this.k && this.U != iq3.k) {
            rl2.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.a0) {
            rl2.a("modifier is updated when deactivated");
        }
        if (!I()) {
            this.V = lq3Var;
            return;
        }
        a(lq3Var);
        if (this.B) {
            G();
        }
    }

    public final void f() {
        this.N = this.M;
        this.M = g63.m;
        nu3 nu3VarA = A();
        Object[] objArr = nu3VarA.k;
        int i = nu3VarA.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var = (i63) objArr[i2];
            if (i63Var.M == g63.l) {
                i63Var.f();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void f0(as6 as6Var) {
        if (qp2.o(this.K, as6Var)) {
            return;
        }
        this.K = as6Var;
        kq3 kq3Var = this.P.f;
        if ((kq3Var.n & 16) != 0) {
            while (kq3Var != null) {
                if ((kq3Var.m & 16) != 0) {
                    ?? M = kq3Var;
                    ?? nu3Var = 0;
                    while (M != 0) {
                        if (M instanceof ep4) {
                            ((ep4) M).H0();
                        } else if ((M.m & 16) != 0 && (M instanceof ic1)) {
                            kq3 kq3Var2 = ((ic1) M).z;
                            int i = 0;
                            M = M;
                            nu3Var = nu3Var;
                            while (kq3Var2 != null) {
                                if ((kq3Var2.m & 16) != 0) {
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
                if ((kq3Var.n & 16) == 0) {
                    return;
                } else {
                    kq3Var = kq3Var.p;
                }
            }
        }
    }

    public final String g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        nu3 nu3VarA = A();
        Object[] objArr = nu3VarA.k;
        int i3 = nu3VarA.m;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((i63) objArr[i4]).g(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    public final void g0() {
        if (this.s <= 0 || !this.v) {
            return;
        }
        this.v = false;
        nu3 nu3Var = this.u;
        if (nu3Var == null) {
            nu3Var = new nu3(0, new i63[16]);
            this.u = nu3Var;
        }
        nu3Var.g();
        nu3 nu3Var2 = (nu3) this.t.k;
        Object[] objArr = nu3Var2.k;
        int i = nu3Var2.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var = (i63) objArr[i2];
            if (i63Var.k) {
                nu3Var.c(nu3Var.m, i63Var.A());
            } else {
                nu3Var.b(i63Var);
            }
        }
        m63 m63Var = this.Q;
        m63Var.p.J = true;
        mj3 mj3Var = m63Var.q;
        if (mj3Var != null) {
            mj3Var.S0();
        }
    }

    public final void h() {
        gb gbVarC;
        q84 q84Var = this.x;
        if (q84Var == null) {
            i63 i63VarU = u();
            rl2.c("Cannot detach node that is already detached!  Tree: " + (i63VarU != null ? i63VarU.g(0) : null));
            lw.m();
            return;
        }
        i63 i63VarU2 = u();
        m63 m63Var = this.Q;
        if (i63VarU2 != null) {
            i63VarU2.D();
            i63VarU2.F();
            m63Var.p.v = g63.m;
            mj3 mj3Var = m63Var.q;
            if (mj3Var != null) {
                mj3Var.T0();
            }
        }
        j63 j63Var = m63Var.p.H;
        j63Var.b = true;
        j63Var.c = false;
        j63Var.e = false;
        j63Var.d = false;
        j63Var.f = false;
        j63Var.g = false;
        j63Var.h = null;
        mj3 mj3Var2 = m63Var.q;
        if (mj3Var2 != null && (gbVarC = mj3Var2.c()) != null) {
            gbVarC.b = true;
            gbVarC.c = false;
            gbVarC.e = false;
            gbVarC.d = false;
            gbVarC.f = false;
            gbVarC.g = false;
            gbVarC.h = null;
        }
        jz3 jz3Var = this.P;
        kq3 kq3Var = jz3Var.e;
        qz3 qz3Var = jz3Var.c.F;
        for (qz3 qz3Var2 = jz3Var.d; !qp2.o(qz3Var2, qz3Var) && qz3Var2 != null; qz3Var2 = qz3Var2.F) {
            qz3Var2.r1();
            if (qz3Var2.E.J()) {
                qz3Var2.m1();
            }
        }
        yj yjVar = this.X;
        if (yjVar != null) {
            yjVar.A(q84Var);
        }
        for (kq3 kq3Var2 = kq3Var; kq3Var2 != null; kq3Var2 = kq3Var2.o) {
            if (kq3Var2.x) {
                kq3Var2.b1();
            }
        }
        this.A = true;
        nu3 nu3Var = (nu3) this.t.k;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((i63) objArr[i2]).h();
        }
        this.A = false;
        while (kq3Var != null) {
            if (kq3Var.x) {
                kq3Var.V0();
            }
            kq3Var = kq3Var.o;
        }
        sd sdVar = (sd) q84Var;
        sdVar.m13getLayoutNodes().g(this.l);
        xl3 xl3Var = sdVar.d0;
        kr krVar = (kr) xl3Var.d;
        ((d45) krVar.l).p(this);
        ((d45) krVar.m).p(this);
        ((d45) krVar.n).p(this);
        ((nu3) ((gm2) xl3Var.e).k).j(this);
        sdVar.U = true;
        qc qcVarM10getAutofillManager = sdVar.getAutofillManager();
        if (qcVarM10getAutofillManager != null && qcVarM10getAutofillManager.r.e(this.l)) {
            qcVarM10getAutofillManager.k.F(qcVarM10getAutofillManager.m, this.l, false);
        }
        sdVar.getRectManager().h(this);
        this.x = null;
        c0(null);
        this.z = 0;
        zl3 zl3Var = m63Var.p;
        zl3Var.s = Integer.MAX_VALUE;
        zl3Var.r = Integer.MAX_VALUE;
        zl3Var.C = false;
        mj3 mj3Var3 = m63Var.q;
        if (mj3Var3 != null) {
            mj3Var3.M0();
        }
        if (jz3Var.c(8)) {
            hm5 hm5Var = this.C;
            this.C = null;
            this.B = false;
            sdVar.getSemanticsOwner().b(this, hm5Var);
            sdVar.y();
        }
    }

    public final void i(pl0 pl0Var, sc2 sc2Var) throws Throwable {
        try {
            this.P.d.R0(pl0Var, sc2Var);
        } catch (Throwable th) {
            Z(th);
            throw null;
        }
    }

    public final void k() {
        if (this.r != null) {
            U(this, false, 5);
        } else {
            W(this, false, 5);
        }
        zl3 zl3Var = this.Q.p;
        tz0 tz0Var = zl3Var.t ? new tz0(zl3Var.n) : null;
        q84 q84Var = this.x;
        if (tz0Var != null) {
            if (q84Var != null) {
                ((sd) q84Var).s(this, tz0Var.a);
            }
        } else if (q84Var != null) {
            ((sd) q84Var).r(true);
        }
    }

    public final List l() {
        mj3 mj3Var = this.Q.q;
        mj3Var.getClass();
        return mj3Var.n0();
    }

    public final List m() {
        return this.Q.p.n0();
    }

    public final List n() {
        return A().f();
    }

    public final List o() {
        return ((nu3) this.t.k).f();
    }

    public final boolean p() {
        return this.Q.p.F;
    }

    public final boolean q() {
        return this.Q.p.E;
    }

    public final g63 r() {
        return this.Q.p.v;
    }

    public final g63 s() {
        g63 g63VarS0;
        mj3 mj3Var = this.Q.q;
        return (mj3Var == null || (g63VarS0 = mj3Var.s0()) == null) ? g63.m : g63VarS0;
    }

    public final gm2 t() {
        gm2 gm2Var = this.H;
        if (gm2Var != null) {
            return gm2Var;
        }
        am3 am3Var = this.G;
        gm2 gm2Var2 = new gm2();
        gm2Var2.k = this;
        gm2Var2.l = ip2.A(am3Var);
        this.H = gm2Var2;
        return gm2Var2;
    }

    public final String toString() {
        return wm8.a(this) + " children: " + ((mu3) n()).k.m + " measurePolicy: " + this.G + " deactivated: " + this.a0 + " isVirtual: " + this.k + " isPlaced: " + J();
    }

    public final i63 u() {
        i63 i63Var = this.w;
        while (i63Var != null && i63Var.k) {
            i63Var = i63Var.w;
        }
        return i63Var;
    }

    public final int v() {
        return this.Q.p.s;
    }

    public final hm5 w() {
        if (I() && !this.a0 && this.P.c(8)) {
            return this.C;
        }
        return null;
    }

    public final float x() {
        return this.Q.p.O;
    }

    public final nu3 y() {
        boolean z = this.F;
        nu3 nu3Var = this.E;
        if (z) {
            nu3Var.g();
            nu3Var.c(nu3Var.m, A());
            Arrays.sort(nu3Var.k, 0, nu3Var.m, e0);
            this.F = false;
        }
        return nu3Var;
    }

    @Override // com.aibrowser.runtime.r84
    public final boolean z() {
        return I();
    }

    public i63(int i) {
        this((i & 1) == 0, jm5.a.addAndGet(1));
    }
}
