package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pg6 {
    public final g83 a;
    public final pg6 b;
    public final String c;
    public final hi4 d;
    public final hi4 f;
    public final hi4 i;
    public final cw5 j;
    public final cw5 k;
    public final hi4 l;
    public final pd1 m;
    public final hi4 e = ip2.A(null);
    public final fi4 g = new fi4(0);
    public final fi4 h = new fi4(Long.MIN_VALUE);

    public pg6(g83 g83Var, pg6 pg6Var, String str) {
        this.a = g83Var;
        this.b = pg6Var;
        this.c = str;
        this.d = ip2.A(g83Var.g());
        this.f = ip2.A(new lg6(g83Var.g(), g83Var.g()));
        Boolean bool = Boolean.FALSE;
        this.i = ip2.A(bool);
        this.j = new cw5();
        this.k = new cw5();
        this.l = ip2.A(bool);
        this.m = zv5.b(new gg6(this, (byte) 1));
        g83Var.u(this);
    }

    public final void a(Object obj, z92 z92Var, int i) {
        int i2;
        z92Var.X(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(obj) : z92Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(this) ? 32 : 16;
        }
        byte b = 0;
        if (!z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.Q();
        } else if (g()) {
            z92Var.W(467722849);
            z92Var.p(false);
        } else {
            z92Var.W(466062241);
            q(obj);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z || objK == wz7Var) {
                objK = zv5.b(new gg6(this, b));
                z92Var.g0(objK);
            }
            if (((Boolean) ((uy5) objK).getValue()).booleanValue()) {
                z92Var.W(466470356);
                Object objK2 = z92Var.K();
                if (objK2 == wz7Var) {
                    objK2 = rl3.A(z92Var);
                    z92Var.g0(objK2);
                }
                d31 d31Var = (d31) objK2;
                boolean zH = z92Var.h(d31Var) | (i3 == 32);
                Object objK3 = z92Var.K();
                if (zH || objK3 == wz7Var) {
                    objK3 = new i50((Object) d31Var, (Object) this, (byte) 17);
                    z92Var.g0(objK3);
                }
                rl3.g(d31Var, this, (k82) objK3, z92Var);
                z92Var.p(false);
            } else {
                z92Var.W(467712929);
                z92Var.p(false);
            }
            z92Var.p(false);
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kv0((byte) 6, i, (Object) this, obj);
        }
    }

    public final long b() {
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((mg6) cw5Var.get(i)).v.g());
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((pg6) cw5Var2.get(i2)).b());
        }
        return jMax;
    }

    public final void c() {
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            mg6 mg6Var = (mg6) cw5Var.get(i);
            mg6Var.p = null;
            mg6Var.o = null;
            mg6Var.s = false;
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pg6) cw5Var2.get(i2)).c();
        }
    }

    public final boolean d() {
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            if (((mg6) cw5Var.get(i)).o != null) {
                return true;
            }
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((pg6) cw5Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        pg6 pg6Var = this.b;
        return pg6Var != null ? pg6Var.e() : this.g.g();
    }

    public final kg6 f() {
        return (kg6) this.f.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        fi4 fi4Var = this.h;
        long jG = fi4Var.g();
        g83 g83Var = this.a;
        if (jG == Long.MIN_VALUE) {
            fi4Var.h(j);
            ((hi4) g83Var.a).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((hi4) g83Var.a).getValue()).booleanValue()) {
            ((hi4) g83Var.a).setValue(Boolean.TRUE);
        }
        o(false);
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            mg6 mg6Var = (mg6) cw5Var.get(i);
            hi4 hi4Var = mg6Var.q;
            hi4 hi4Var2 = mg6Var.q;
            if (!((Boolean) hi4Var.getValue()).booleanValue()) {
                long jB = z ? mg6Var.a().b() : j;
                mg6Var.d(mg6Var.a().f(jB));
                mg6Var.u = mg6Var.a().d(jB);
                if (mg6Var.a().e(jB)) {
                    hi4Var2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) hi4Var2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            pg6 pg6Var = (pg6) cw5Var2.get(i2);
            hi4 hi4Var3 = pg6Var.d;
            g83 g83Var2 = pg6Var.a;
            if (!qp2.o(hi4Var3.getValue(), g83Var2.g())) {
                pg6Var.h(j, z);
            }
            if (!qp2.o(pg6Var.d.getValue(), g83Var2.g())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.h.h(Long.MIN_VALUE);
        g83 g83Var = this.a;
        if (g83Var instanceof lu3) {
            g83Var.r(this.d.getValue());
        }
        n(0L);
        ((hi4) g83Var.a).setValue(Boolean.FALSE);
        cw5 cw5Var = this.k;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            ((pg6) cw5Var.get(i)).i();
        }
    }

    public final void j(float f) {
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            mg6 mg6Var = (mg6) cw5Var.get(i);
            mg6Var.getClass();
            if (f == -4.0f || f == -5.0f) {
                h56 h56Var = mg6Var.p;
                if (h56Var != null) {
                    mg6Var.a().h(h56Var.c);
                    mg6Var.o = null;
                    mg6Var.p = null;
                }
                Object obj = f == -4.0f ? mg6Var.a().d : mg6Var.a().c;
                mg6Var.a().h(obj);
                mg6Var.a().i(obj);
                mg6Var.d(obj);
                mg6Var.v.h(mg6Var.a().b());
            } else {
                mg6Var.r.h(f);
            }
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pg6) cw5Var2.get(i2)).j(f);
        }
    }

    public final void k(Object obj, Object obj2) {
        this.h.h(Long.MIN_VALUE);
        g83 g83Var = this.a;
        ((hi4) g83Var.a).setValue(Boolean.FALSE);
        boolean zG = g();
        hi4 hi4Var = this.d;
        if (!zG || !qp2.o(g83Var.g(), obj) || !qp2.o(hi4Var.getValue(), obj2)) {
            if (!qp2.o(g83Var.g(), obj) && (g83Var instanceof lu3)) {
                g83Var.r(obj);
            }
            hi4Var.setValue(obj2);
            this.l.setValue(Boolean.TRUE);
            this.f.setValue(new lg6(obj, obj2));
        }
        cw5 cw5Var = this.k;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            pg6 pg6Var = (pg6) cw5Var.get(i);
            pg6Var.getClass();
            if (pg6Var.g()) {
                pg6Var.k(pg6Var.a.g(), pg6Var.d.getValue());
            }
        }
        cw5 cw5Var2 = this.j;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((mg6) cw5Var2.get(i2)).b(0L);
        }
    }

    public final void l(long j) {
        fi4 fi4Var = this.h;
        if (fi4Var.g() == Long.MIN_VALUE) {
            fi4Var.h(j);
        }
        n(j);
        o(false);
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            ((mg6) cw5Var.get(i)).b(j);
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            pg6 pg6Var = (pg6) cw5Var2.get(i2);
            if (!qp2.o(pg6Var.d.getValue(), pg6Var.a.g())) {
                pg6Var.l(j);
            }
        }
    }

    public final void m(pj5 pj5Var) {
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            mg6 mg6Var = (mg6) cw5Var.get(i);
            hi4 hi4Var = mg6Var.t;
            if (!qp2.o(mg6Var.a().c, mg6Var.a().d)) {
                mg6Var.p = mg6Var.a();
                mg6Var.o = pj5Var;
            }
            mg6Var.n.setValue(new h56(mg6Var.x, mg6Var.k, hi4Var.getValue(), hi4Var.getValue(), mg6Var.u.c()));
            mg6Var.v.h(mg6Var.a().b());
            mg6Var.s = true;
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pg6) cw5Var2.get(i2)).m(pj5Var);
        }
    }

    public final void n(long j) {
        if (this.b == null) {
            this.g.h(j);
        }
    }

    public final void o(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void p() {
        h56 h56Var;
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            mg6 mg6Var = (mg6) cw5Var.get(i);
            pj5 pj5Var = mg6Var.o;
            if (pj5Var != null && (h56Var = mg6Var.p) != null) {
                long jV = rl3.V(pj5Var.g * ((double) pj5Var.d));
                Object objF = h56Var.f(jV);
                if (mg6Var.s) {
                    mg6Var.a().i(objF);
                }
                mg6Var.a().h(objF);
                mg6Var.v.h(mg6Var.a().b());
                if (mg6Var.r.g() == -2.0f || mg6Var.s) {
                    mg6Var.d(objF);
                } else {
                    mg6Var.b(mg6Var.y.e());
                }
                if (jV >= pj5Var.g) {
                    mg6Var.o = null;
                    mg6Var.p = null;
                } else {
                    pj5Var.c = false;
                }
            }
        }
        cw5 cw5Var2 = this.k;
        int size2 = cw5Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((pg6) cw5Var2.get(i2)).p();
        }
    }

    public final void q(Object obj) {
        hi4 hi4Var = this.d;
        if (qp2.o(hi4Var.getValue(), obj)) {
            return;
        }
        this.f.setValue(new lg6(hi4Var.getValue(), obj));
        g83 g83Var = this.a;
        if (!qp2.o(g83Var.g(), hi4Var.getValue())) {
            g83Var.r(hi4Var.getValue());
        }
        hi4Var.setValue(obj);
        if (this.h.g() == Long.MIN_VALUE) {
            o(true);
        }
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        for (int i = 0; i < size; i++) {
            ((mg6) cw5Var.get(i)).r.h(-2.0f);
        }
    }

    public final String toString() {
        cw5 cw5Var = this.j;
        int size = cw5Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((mg6) cw5Var.get(i)) + ", ";
        }
        return str;
    }
}
