package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ml extends a53 implements o82 {
    public final /* synthetic */ Object l;
    public final /* synthetic */ pg6 m;
    public final /* synthetic */ rl4 n;
    public final /* synthetic */ k82 o;
    public final /* synthetic */ xl p;
    public final /* synthetic */ cw5 q;
    public final /* synthetic */ mv0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml(Object obj, pg6 pg6Var, rl4 rl4Var, k82 k82Var, xl xlVar, cw5 cw5Var, mv0 mv0Var) {
        super(2);
        this.l = obj;
        this.m = pg6Var;
        this.n = rl4Var;
        this.o = k82Var;
        this.p = xlVar;
        this.q = cw5Var;
        this.r = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        t01 t01Var;
        gw1 gw1Var;
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            pg6 pg6Var = this.m;
            hi4 hi4Var = pg6Var.e;
            hi4 hi4Var2 = pg6Var.d;
            Object value = hi4Var.getValue();
            Object obj3 = this.l;
            boolean zG = z92Var.g(qp2.o(obj3, value));
            Object objK = z92Var.K();
            k82 k82Var = this.o;
            rl4 rl4Var = this.n;
            wz7 wz7Var = dx0.a;
            xl xlVar = this.p;
            if (zG || objK == wz7Var) {
                if (!qp2.o(obj3, hi4Var.getValue()) || rl4Var == null) {
                    t01Var = (qp2.o(obj3, pg6Var.f().a()) || qp2.o(obj3, pg6Var.f().c())) ? (t01) k82Var.A(xlVar) : (t01) k82Var.A(new rl4(xlVar, pg6Var.f().a(), obj3));
                } else {
                    t01Var = (t01) k82Var.A(rl4Var);
                }
                objK = t01Var;
                z92Var.g0(objK);
            }
            t01 t01Var2 = (t01) objK;
            boolean zG2 = z92Var.g(qp2.o(pg6Var.f().c(), obj3)) | z92Var.g(qp2.o(obj3, hi4Var.getValue()));
            Object objK2 = z92Var.K();
            if (zG2 || objK2 == wz7Var) {
                if (qp2.o(pg6Var.f().c(), obj3) || (qp2.o(obj3, hi4Var.getValue()) && rl4Var != null)) {
                    gw1Var = gw1.b;
                } else {
                    gw1Var = (qp2.o(obj3, pg6Var.f().a()) || qp2.o(obj3, pg6Var.f().c())) ? ((t01) k82Var.A(xlVar)).b : ((t01) k82Var.A(new rl4(xlVar, obj3, pg6Var.f().a()))).b;
                }
                objK2 = gw1Var;
                z92Var.g0(objK2);
            }
            gw1 gw1Var2 = (gw1) objK2;
            Object objK3 = z92Var.K();
            if (objK3 == wz7Var) {
                objK3 = new sl(qp2.o(obj3, hi4Var2.getValue()));
                z92Var.g0(objK3);
            }
            sl slVar = (sl) objK3;
            boolean z = false;
            pt1 pt1Var = t01Var2.a;
            az6 az6Var = new az6(t01Var2.c.g(), obj3);
            slVar.k.setValue(Boolean.valueOf(qp2.o(obj3, hi4Var2.getValue())));
            if (qp2.o(obj3, hi4Var.getValue()) && !qp2.o(obj3, hi4Var2.getValue()) && !qp2.o(obj3, pg6Var.a.g())) {
                z = true;
            }
            slVar.l.setValue(Boolean.valueOf(z));
            lq3 lq3VarY0 = az6Var.y0(slVar);
            boolean zH = z92Var.h(obj3);
            Object objK4 = z92Var.K();
            if (zH || objK4 == wz7Var) {
                objK4 = new ol(obj3, (byte) 2);
                z92Var.g0(objK4);
            }
            k82 k82Var2 = (k82) objK4;
            boolean zF = z92Var.f(gw1Var2);
            Object objK5 = z92Var.K();
            if (zF || objK5 == wz7Var) {
                objK5 = new il(gw1Var2);
                z92Var.g0(objK5);
            }
            qp2.b(this.m, k82Var2, lq3VarY0, pt1Var, gw1Var2, (o82) objK5, ds3.e0(1831990167, new ll(obj3, this.q, xlVar, this.r), z92Var), z92Var, 100663296);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
