package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uu5 implements p82 {
    public final /* synthetic */ xu5 k;
    public final /* synthetic */ xu5 l;
    public final /* synthetic */ fx1 m;
    public final /* synthetic */ String n;

    public uu5(xu5 xu5Var, xu5 xu5Var2, fx1 fx1Var, String str) {
        this.k = xu5Var;
        this.l = xu5Var2;
        this.m = fx1Var;
        this.n = str;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        o82 o82Var = (o82) obj;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= z92Var.h(o82Var) ? 4 : 2;
        }
        if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
            xu5 xu5Var = this.l;
            final xu5 xu5Var2 = this.k;
            final boolean zO = qp2.o(xu5Var2, xu5Var);
            qx5 qx5VarA = vp2.A(qr3.n, z92Var);
            boolean zF = z92Var.f(xu5Var2);
            Object obj4 = this.m;
            boolean zH = zF | z92Var.h(obj4);
            Object objK = z92Var.K();
            Object obj5 = dx0.a;
            if (zH || objK == obj5) {
                objK = new m73(xu5Var2, obj4, (byte) 20);
                z92Var.g0(objK);
            }
            z72 z72Var = (z72) objK;
            Object objK2 = z92Var.K();
            if (objK2 == obj5) {
                objK2 = t60.c(!zO ? 1.0f : 0.0f);
                z92Var.g0(objK2);
            }
            al alVar = (al) objK2;
            Boolean boolValueOf = Boolean.valueOf(zO);
            boolean zH2 = z92Var.h(alVar) | z92Var.g(zO) | z92Var.h(qx5VarA) | z92Var.f(z72Var);
            Object objK3 = z92Var.K();
            if (zH2 || objK3 == obj5) {
                Object wu5Var = new wu5(alVar, zO, qx5VarA, z72Var, null);
                z92Var.g0(wu5Var);
                objK3 = wu5Var;
            }
            rl3.i((o82) objK3, z92Var, boolValueOf);
            om omVar = alVar.c;
            Object objA = vp2.A(qr3.l, z92Var);
            Object objK4 = z92Var.K();
            if (objK4 == obj5) {
                objK4 = t60.c(zO ? 0.8f : 1.0f);
                z92Var.g0(objK4);
            }
            al alVar2 = (al) objK4;
            Boolean boolValueOf2 = Boolean.valueOf(zO);
            boolean zH3 = z92Var.h(alVar2) | z92Var.g(zO) | z92Var.h(objA);
            Object objK5 = z92Var.K();
            if (zH3 || objK5 == obj5) {
                Object vuVar = new vu(alVar2, zO, objA, null, (byte) 2);
                z92Var.g0(vuVar);
                objK5 = vuVar;
            }
            rl3.i((o82) objK5, z92Var, boolValueOf2);
            om omVar2 = alVar2.c;
            lq3 lq3VarG = y75.G(iq3.k, ((Number) omVar2.l.getValue()).floatValue(), ((Number) omVar2.l.getValue()).floatValue(), ((Number) omVar.l.getValue()).floatValue(), 0.0f, null, 131064);
            boolean zG = z92Var.g(zO) | z92Var.f(xu5Var2);
            final String str = this.n;
            boolean zF2 = zG | z92Var.f(str);
            Object objK6 = z92Var.K();
            if (zF2 || objK6 == obj5) {
                objK6 = new k82() { // from class: com.aibrowser.runtime.tu5
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj6) {
                        um5 um5Var = (um5) obj6;
                        if (zO) {
                            sm5.l(um5Var, 0);
                        }
                        p73 p73Var = new p73(xu5Var2, (byte) 20);
                        yz2[] yz2VarArr = sm5.a;
                        um5Var.a(gm5.v, new q2(null, p73Var));
                        sm5.m(um5Var, str);
                        return nm6.a;
                    }
                };
                z92Var.g0(objK6);
            }
            lq3 lq3VarA = jm5.a(lq3VarG, false, (k82) objK6);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarA);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3VarC);
            qu2.M(wz7.o, z92Var, zl4VarL);
            tv0 tv0Var = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var);
            }
            qu2.M(wz7.n, z92Var, lq3VarD0);
            o82Var.invoke(z92Var, Integer.valueOf(iIntValue & 14));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
