package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mg6 implements uy5 {
    public final ji6 k;
    public final hi4 l;
    public final hi4 m;
    public final hi4 n;
    public pj5 o;
    public h56 p;
    public final hi4 q;
    public final di4 r;
    public boolean s;
    public final hi4 t;
    public tm u;
    public final fi4 v;
    public boolean w;
    public final qx5 x;
    public final /* synthetic */ pg6 y;

    public mg6(pg6 pg6Var, Object obj, tm tmVar, ji6 ji6Var) {
        this.y = pg6Var;
        this.k = ji6Var;
        hi4 hi4VarA = ip2.A(obj);
        this.l = hi4VarA;
        Object objA = null;
        hi4 hi4VarA2 = ip2.A(b91.R(0.0f, 0.0f, null, 7));
        this.m = hi4VarA2;
        this.n = ip2.A(new h56((mz1) hi4VarA2.getValue(), ji6Var, obj, hi4VarA.getValue(), tmVar));
        this.q = ip2.A(Boolean.TRUE);
        this.r = new di4(-1.0f);
        this.t = ip2.A(obj);
        this.u = tmVar;
        this.v = new fi4(a().b());
        Float f = (Float) rt6.a.get(ji6Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            tm tmVar2 = (tm) ji6Var.a.A(obj);
            int iB = tmVar2.b();
            for (int i = 0; i < iB; i++) {
                tmVar2.e(i, fFloatValue);
            }
            objA = this.k.b.A(tmVar2);
        }
        this.x = b91.R(0.0f, 0.0f, objA, 3);
    }

    public final h56 a() {
        return (h56) this.n.getValue();
    }

    public final void b(long j) {
        if (this.r.g() == -1.0f) {
            this.w = true;
            if (qp2.o(a().c, a().d)) {
                d(a().c);
            } else {
                d(a().f(j));
                this.u = a().d(j);
            }
        }
    }

    public final void d(Object obj) {
        this.t.setValue(obj);
    }

    public final void e(Object obj, boolean z) {
        h56 h56Var = this.p;
        Object obj2 = h56Var != null ? h56Var.c : null;
        hi4 hi4Var = this.l;
        boolean zO = qp2.o(obj2, hi4Var.getValue());
        fi4 fi4Var = this.v;
        hi4 hi4Var2 = this.n;
        mz1 mz1Var = this.x;
        if (zO) {
            hi4Var2.setValue(new h56(mz1Var, this.k, obj, obj, this.u.c()));
            this.s = true;
            fi4Var.h(a().b());
            return;
        }
        hi4 hi4Var3 = this.m;
        if (!z || this.w || (((mz1) hi4Var3.getValue()) instanceof qx5)) {
            mz1Var = (mz1) hi4Var3.getValue();
        }
        pg6 pg6Var = this.y;
        hi4Var2.setValue(new h56(pg6Var.e() <= 0 ? mz1Var : new ly5(mz1Var, pg6Var.e()), this.k, obj, hi4Var.getValue(), this.u));
        fi4Var.h(a().b());
        this.s = false;
        pg6Var.o(true);
        if (pg6Var.g()) {
            cw5 cw5Var = pg6Var.j;
            int size = cw5Var.size();
            for (int i = 0; i < size; i++) {
                mg6 mg6Var = (mg6) cw5Var.get(i);
                mg6Var.v.g();
                mg6Var.b(0L);
            }
            pg6Var.o(false);
        }
    }

    public final void f(Object obj, Object obj2, mz1 mz1Var) {
        this.l.setValue(obj2);
        this.m.setValue(mz1Var);
        if (qp2.o(a().d, obj) && qp2.o(a().c, obj2)) {
            return;
        }
        e(obj, false);
    }

    public final void g(Object obj, mz1 mz1Var, Object obj2, tm tmVar) {
        Object value;
        if (this.s) {
            h56 h56Var = this.p;
            if (qp2.o(obj, h56Var != null ? h56Var.c : null)) {
                return;
            }
        }
        hi4 hi4Var = this.l;
        boolean zO = qp2.o(hi4Var.getValue(), obj);
        di4 di4Var = this.r;
        if (zO && di4Var.g() == -1.0f && (obj2 == null || obj2.equals(a().d))) {
            return;
        }
        hi4Var.setValue(obj);
        this.m.setValue(mz1Var);
        if (obj2 == null) {
            value = di4Var.g() == -3.0f ? obj : this.t.getValue();
        } else {
            value = obj2;
        }
        if (obj2 != null) {
            d(value);
            if (tmVar != null) {
                this.u = tmVar;
            }
        }
        hi4 hi4Var2 = this.q;
        e(value, !((Boolean) hi4Var2.getValue()).booleanValue());
        hi4Var2.setValue(Boolean.valueOf(di4Var.g() == -3.0f));
        if (di4Var.g() >= 0.0f) {
            d(a().f((long) (di4Var.g() * a().b())));
        } else if (di4Var.g() == -3.0f) {
            d(obj);
        }
        this.s = false;
        di4Var.h(-1.0f);
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return this.t.getValue();
    }

    public final String toString() {
        return "current value: " + this.t.getValue() + ", target: " + this.l.getValue() + ", spec: " + ((mz1) this.m.getValue());
    }
}
