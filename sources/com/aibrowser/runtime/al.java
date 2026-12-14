package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class al {
    public final ji6 a;
    public final Object b;
    public final om c;
    public final hi4 d;
    public final hi4 e;
    public final xu3 f;
    public final qx5 g;
    public final tm h;
    public final tm i;
    public final tm j;
    public final tm k;

    public al(Object obj, ji6 ji6Var, Object obj2) {
        this.a = ji6Var;
        this.b = obj2;
        om omVar = new om(ji6Var, obj, null, 60);
        this.c = omVar;
        this.d = ip2.A(Boolean.FALSE);
        this.e = ip2.A(obj);
        this.f = new xu3();
        this.g = new qx5(obj2);
        tm tmVar = omVar.m;
        boolean z = tmVar instanceof pm;
        tm tmVar2 = z ? t60.o : tmVar instanceof qm ? t60.p : tmVar instanceof rm ? t60.q : t60.r;
        this.h = tmVar2;
        tm tmVar3 = z ? t60.k : tmVar instanceof qm ? t60.l : tmVar instanceof rm ? t60.m : t60.n;
        this.i = tmVar3;
        this.j = tmVar2;
        this.k = tmVar3;
    }

    public static Object a(al alVar, Object obj, nm nmVar, g11 g11Var, int i) {
        if ((i & 2) != 0) {
            nmVar = alVar.g;
        }
        Object objA = alVar.a.b.A(alVar.c.m);
        return xu3.a(alVar.f, new yk(alVar, objA, r78.a(nmVar, alVar.a, alVar.d(), obj, objA), alVar.c.n, null), g11Var);
    }

    public final Object b(Object obj) {
        tm tmVar = this.h;
        tm tmVar2 = this.j;
        boolean zO = qp2.o(tmVar2, tmVar);
        tm tmVar3 = this.k;
        if (!zO || !qp2.o(tmVar3, this.i)) {
            ji6 ji6Var = this.a;
            tm tmVar4 = (tm) ji6Var.a.A(obj);
            int iB = tmVar4.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (tmVar4.a(i) < tmVar2.a(i) || tmVar4.a(i) > tmVar3.a(i)) {
                    tmVar4.e(i, et2.n(tmVar4.a(i), tmVar2.a(i), tmVar3.a(i)));
                    z = true;
                }
            }
            if (z) {
                return ji6Var.b.A(tmVar4);
            }
        }
        return obj;
    }

    public final void c() {
        om omVar = this.c;
        omVar.m.d();
        omVar.n = Long.MIN_VALUE;
        this.d.setValue(Boolean.FALSE);
    }

    public final Object d() {
        return this.c.l.getValue();
    }

    public final Object e(g11 g11Var, Object obj) {
        Object objA = xu3.a(this.f, new zk(this, obj, null), g11Var);
        return objA == e31.k ? objA : nm6.a;
    }

    public /* synthetic */ al(Object obj, ji6 ji6Var, Object obj2, int i) {
        this(obj, ji6Var, (i & 4) != 0 ? null : obj2);
    }
}
