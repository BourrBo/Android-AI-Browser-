package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class y96 {
    public final v96 A;
    public boolean B;
    public final im6 a;
    public uc3 d;
    public z72 g;
    public fr0 h;
    public d31 i;
    public fo4 j;
    public wd2 k;
    public o32 l;
    public final hi4 m;
    public final hi4 n;
    public long o;
    public zb6 p;
    public long q;
    public final hi4 r;
    public final hi4 s;
    public int t;
    public bb6 u;
    public qs5 v;
    public zb6 w;
    public final hi4 x;
    public final ve6 y;
    public final w96 z;
    public k34 b = ip6.a;
    public k82 c = new so5(7);
    public final hi4 e = ip2.A(new bb6(7, 0, (String) null));
    public st6 f = lr0.O;

    public y96(im6 im6Var) {
        this.a = im6Var;
        Boolean bool = Boolean.TRUE;
        this.m = ip2.A(bool);
        this.n = ip2.A(bool);
        this.o = 0L;
        this.q = 0L;
        this.r = ip2.A(null);
        this.s = ip2.A(null);
        this.t = -1;
        this.u = new bb6(7, 0L, (String) null);
        this.x = ip2.A(Boolean.FALSE);
        this.y = new ve6();
        this.z = new w96(this);
        this.A = new v96(this);
    }

    public static bb6 b(an anVar, long j) {
        return new bb6(anVar, j, (zb6) null);
    }

    public final vx5 a(boolean z) {
        d31 d31Var = this.i;
        if (d31Var == null) {
            return null;
        }
        return qp2.U(d31Var, null, g31.n, new s96(this, z, null), 1);
    }

    public final void c() {
        d31 d31Var = this.i;
        if (d31Var != null) {
            qp2.U(d31Var, null, g31.n, new sc((byte) 19, null, this), 1);
        }
    }

    public final void d(c34 c34Var) {
        if (!zb6.d(l().b)) {
            uc3 uc3Var = this.d;
            qb6 qb6VarD = uc3Var != null ? uc3Var.d() : null;
            int iF = (c34Var == null || qb6VarD == null) ? zb6.f(l().b) : this.b.e(qb6VarD.b(c34Var.a, true));
            bb6 bb6VarA = bb6.a(l(), null, fo2.d(iF, iF), 5);
            this.c.A(bb6VarA);
            this.w = new zb6(bb6VarA.b);
        }
        r((c34Var == null || l().a.l.length() <= 0) ? md2.k : md2.m);
        u(false);
    }

    public final void e(boolean z) {
        o32 o32Var;
        uc3 uc3Var = this.d;
        if (uc3Var != null && !uc3Var.b() && (o32Var = this.l) != null) {
            o32.a(o32Var);
        }
        this.u = l();
        u(z);
        r(md2.l);
    }

    public final gh4 f() {
        String str;
        zb6 zb6Var;
        an anVarK = k();
        if (anVarK == null || (str = anVarK.l) == null || (zb6Var = this.w) == null) {
            return null;
        }
        long j = zb6Var.a;
        return new gh4(str, new zb6(fo2.d(this.b.i((int) (j >> 32)), this.b.i((int) (j & 4294967295L)))));
    }

    public final c34 g() {
        return (c34) this.s.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    public final long j(boolean z) {
        qb6 qb6VarD;
        long j;
        uc3 uc3Var = this.d;
        if (uc3Var == null || (qb6VarD = uc3Var.d()) == null) {
            return 9205357640488583168L;
        }
        pb6 pb6Var = qb6VarD.a;
        an anVarK = k();
        if (anVarK == null) {
            return 9205357640488583168L;
        }
        if (!qp2.o(anVarK.l, pb6Var.a.a.l)) {
            return 9205357640488583168L;
        }
        bb6 bb6VarL = l();
        if (z) {
            long j2 = bb6VarL.b;
            int i = zb6.c;
            j = j2 >> 32;
        } else {
            long j3 = bb6VarL.b;
            int i2 = zb6.c;
            j = j3 & 4294967295L;
        }
        return k78.c(pb6Var, this.b.i((int) j), z, zb6.h(l().b));
    }

    public final an k() {
        uc3 uc3Var = this.d;
        if (uc3Var != null) {
            return uc3Var.a.a;
        }
        return null;
    }

    public final bb6 l() {
        return (bb6) this.e.getValue();
    }

    public final void m() {
        vx5 vx5Var;
        c76 c76Var = this.y.a;
        if (c76Var == null || (vx5Var = c76Var.E) == null) {
            return;
        }
        vx5Var.a(null);
        c76Var.E = null;
    }

    public final void n(zb6 zb6Var) {
        an anVarK;
        String str;
        d31 d31Var;
        if (zb6Var == null) {
            return;
        }
        long j = zb6Var.a;
        fo4 fo4Var = this.j;
        if (fo4Var == null || (anVarK = k()) == null || (str = anVarK.l) == null) {
            return;
        }
        k34 k34Var = this.b;
        long jD = fo2.d(k34Var.i((int) (j >> 32)), k34Var.i((int) (j & 4294967295L)));
        if (str.length() <= 0 || zb6.d(jD) || (d31Var = this.i) == null) {
            return;
        }
        qp2.U(d31Var, null, null, new h01(fo4Var, str, jD, zb6Var, this, k34Var, null), 3);
    }

    public final void o() {
        d31 d31Var = this.i;
        if (d31Var != null) {
            qp2.U(d31Var, null, g31.n, new tt0((byte) 3, null, this), 1);
        }
    }

    public final void p(c34 c34Var) {
        this.s.setValue(c34Var);
    }

    public final void q(kd2 kd2Var) {
        this.r.setValue(kd2Var);
    }

    public final void r(md2 md2Var) {
        uc3 uc3Var = this.d;
        if (uc3Var != null) {
            if (uc3Var.a() == md2Var) {
                uc3Var = null;
            }
            if (uc3Var != null) {
                uc3Var.k.setValue(md2Var);
            }
        }
    }

    public final void s() {
        uc3 uc3Var;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            if (!i() || ((uc3Var = this.d) != null && !((Boolean) uc3Var.q.getValue()).booleanValue())) {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
            } else {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
                this.y.a();
            }
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(h11 h11Var) {
        x96 x96Var;
        if (h11Var instanceof x96) {
            x96Var = (x96) h11Var;
            int i = x96Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                x96Var.n = i - Integer.MIN_VALUE;
            } else {
                x96Var = new x96(this, h11Var);
            }
        } else {
            x96Var = new x96(this, h11Var);
        }
        Object objValueOf = x96Var.l;
        int i2 = x96Var.n;
        if (i2 == 0) {
            et2.M(objValueOf);
            fr0 fr0Var = this.h;
            if (fr0Var != null) {
                x96Var.k = this;
                x96Var.n = 1;
                objValueOf = Boolean.valueOf(bd8.a(fr0Var));
                Object obj = e31.k;
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return nm6.a;
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = x96Var.k;
        et2.M(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.x.setValue(bool);
        return nm6.a;
    }

    public final void u(boolean z) {
        uc3 uc3Var = this.d;
        if (uc3Var != null) {
            uc3Var.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            s();
        } else {
            m();
        }
    }

    public final long v(bb6 bb6Var, long j, boolean z, boolean z2, rk5 rk5Var, boolean z3, xd2 xd2Var) {
        qb6 qb6VarD;
        char c;
        wd2 wd2Var;
        uc3 uc3Var = this.d;
        if (uc3Var == null || (qb6VarD = uc3Var.d()) == null) {
            return zb6.b;
        }
        k34 k34Var = this.b;
        long j2 = bb6Var.b;
        an anVar = bb6Var.a;
        int i = zb6.c;
        long jD = fo2.d(k34Var.i((int) (j2 >> 32)), this.b.i((int) (j2 & 4294967295L)));
        boolean z4 = false;
        int iB = qb6VarD.b(j, false);
        int i2 = (z2 || z) ? iB : (int) (jD >> 32);
        int i3 = (!z2 || z) ? iB : (int) (jD & 4294967295L);
        qs5 qs5Var = this.v;
        int i4 = -1;
        if (z || qs5Var == null) {
            c = ' ';
        } else {
            c = ' ';
            int i5 = this.t;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        qs5 qs5VarC = au7.c(qb6VarD.a, i2, i3, i4, jD, z, z2);
        if (qs5VarC.f(qs5Var)) {
            this.v = qs5VarC;
            this.t = iB;
            qk5 qk5VarA = rk5Var.a(qs5VarC);
            long jD2 = fo2.d(this.b.e(qk5VarA.c().a()), this.b.e(qk5VarA.b().a()));
            if (!zb6.c(jD2, j2)) {
                boolean z5 = zb6.h(jD2) != zb6.h(j2) && zb6.c(fo2.d((int) (4294967295L & jD2), (int) (jD2 >> c)), j2);
                boolean z6 = zb6.d(jD2) && zb6.d(j2);
                if (z3 && anVar.l.length() > 0 && !z5 && !z6 && xd2Var != null && (wd2Var = this.k) != null) {
                    ((tn4) wd2Var).a(xd2Var.c());
                }
                this.c.A(b(anVar, jD2));
                this.w = new zb6(jD2);
                if (!z3) {
                    u(!zb6.d(jD2));
                }
                uc3 uc3Var2 = this.d;
                if (uc3Var2 != null) {
                    uc3Var2.q.setValue(Boolean.valueOf(z3));
                }
                uc3 uc3Var3 = this.d;
                if (uc3Var3 != null) {
                    uc3Var3.m.setValue(Boolean.valueOf(!zb6.d(jD2) && t68.d(this, true)));
                }
                uc3 uc3Var4 = this.d;
                if (uc3Var4 != null) {
                    uc3Var4.n.setValue(Boolean.valueOf(!zb6.d(jD2) && t68.d(this, false)));
                }
                uc3 uc3Var5 = this.d;
                if (uc3Var5 != null) {
                    if (zb6.d(jD2) && t68.d(this, true)) {
                        z4 = true;
                    }
                    uc3Var5.o.setValue(Boolean.valueOf(z4));
                }
                return jD2;
            }
        }
        return j2;
    }
}
