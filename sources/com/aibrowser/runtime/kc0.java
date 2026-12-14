package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kc0 implements p82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ kc0(String str, wc0 wc0Var, boolean z, k36 k36Var) {
        this.m = str;
        this.n = wc0Var;
        this.l = z;
        this.o = k36Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        zn1 zn1Var;
        long j;
        boolean z;
        String strH;
        String strH2;
        k36 k36Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xx0 xx0Var = i63.c0;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        boolean z2 = this.l;
        switch (b) {
            case 0:
                String str = (String) obj6;
                wc0 wc0Var = (wc0) obj5;
                k36 k36Var2 = (k36) obj4;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    zy1 zy1Var = qt5.a;
                    lq3 lq3VarW = ds3.W(zy1Var, 14.0f);
                    mw mwVar = ds3.c;
                    v30 v30Var = lr0.x;
                    gt0 gt0VarA = et0.a(mwVar, v30Var, z92Var, 0);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var, gt0VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var, numValueOf);
                    qu2.F(z92Var);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var, lq3VarD0);
                    la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
                    int iHashCode2 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL2 = z92Var.l();
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarD1 = he.d0(z92Var, iq3Var);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var, z92Var, la5VarA);
                    qu2.M(tv0Var2, z92Var, zl4VarL2);
                    ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                    qu2.M(tv0Var4, z92Var, lq3VarD1);
                    boolean z3 = wc0Var.g;
                    hj2 hj2VarJ = z3 ? lb8.j() : a58.a();
                    if (z2) {
                        z92Var.W(-1762655223);
                        zn1 zn1Var2 = ws0.a;
                        zn1Var = zn1Var2;
                        j = ((us0) z92Var.j(zn1Var2)).a;
                        z92Var.p(false);
                    } else {
                        z92Var.W(-1762568640);
                        zn1 zn1Var3 = ws0.a;
                        zn1Var = zn1Var3;
                        j = ((us0) z92Var.j(zn1Var3)).s;
                        z92Var.p(false);
                    }
                    zn1 zn1Var4 = zn1Var;
                    li2.a(hj2VarJ, null, null, j, z92Var, 48, 4);
                    lq3 lq3VarZ = ds3.Z(new y63(1.0f, true), 10.0f, 0.0f, 0.0f, 0.0f, 14);
                    gt0 gt0VarA2 = et0.a(mwVar, v30Var, z92Var, 0);
                    int iHashCode3 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL3 = z92Var.l();
                    lq3 lq3VarD2 = he.d0(z92Var, lq3VarZ);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var, z92Var, gt0VarA2);
                    qu2.M(tv0Var2, z92Var, zl4VarL3);
                    ps4.t(iHashCode3, z92Var, tv0Var3, z92Var);
                    qu2.M(tv0Var4, z92Var, lq3VarD2);
                    String str2 = wc0Var.c;
                    if (j06.o0(str2)) {
                        str2 = wc0Var.b;
                    }
                    mb6.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var, 0, 24960, 241662);
                    String str3 = wc0Var.b;
                    zn1 zn1Var5 = bl6.a;
                    String strH3 = null;
                    mb6.b(str3, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var.j(zn1Var5)).o, z92Var, 0, 24960, 110590);
                    z92Var.p(true);
                    z92Var.p(true);
                    if (wc0Var.f) {
                        z = false;
                        strH = l8.h(z92Var, -2034597805, R.string.browser_pinned, z92Var, false);
                    } else {
                        z = false;
                        z92Var.W(1352021041);
                        z92Var.p(false);
                        strH = null;
                    }
                    if (z3) {
                        strH2 = l8.h(z92Var, -2034594860, R.string.browser_private, z92Var, z);
                    } else {
                        z92Var.W(1352113297);
                        z92Var.p(z);
                        strH2 = null;
                    }
                    if (z2) {
                        strH3 = l8.h(z92Var, -2034592109, R.string.browser_active, z92Var, z);
                    } else {
                        z92Var.W(1352197617);
                        z92Var.p(z);
                    }
                    mb6.b(is0.L0(ix.I0(new String[]{str, strH, strH2, strH3}), " · ", null, null, null, 62), ds3.Z(iq3Var, 0.0f, 10.0f, 0.0f, 0.0f, 13), ((us0) z92Var.j(zn1Var4)).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var5)).n, z92Var, 48, 0, 131064);
                    z92 z92Var2 = z92Var;
                    la5 la5VarA2 = ka5.a(ds3.b, lr0.u, z92Var2, 6);
                    int iHashCode4 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL4 = z92Var2.l();
                    lq3 lq3VarD3 = he.d0(z92Var2, zy1Var);
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(tv0Var, z92Var2, la5VarA2);
                    qu2.M(tv0Var2, z92Var2, zl4VarL4);
                    ps4.t(iHashCode4, z92Var2, tv0Var3, z92Var2);
                    qu2.M(tv0Var4, z92Var2, lq3VarD3);
                    wz7 wz7Var = dx0.a;
                    if (z3) {
                        k36Var = k36Var2;
                        z92Var2.W(-311557967);
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(-312056726);
                        boolean zF = z92Var2.f(k36Var) | z92Var2.h(wc0Var);
                        Object objK = z92Var2.K();
                        if (zF || objK == wz7Var) {
                            k36Var = k36Var2;
                            objK = new qa0(k36Var, wc0Var, (byte) 0);
                            z92Var2.g0(objK);
                        }
                        ym7.a((z72) objK, null, false, null, null, ds3.e0(-111921736, new ik3(wc0Var, (byte) 14), z92Var2), z92Var2, 1572864, 62);
                        boolean zF2 = z92Var2.f(k36Var) | z92Var2.h(wc0Var);
                        Object objK2 = z92Var2.K();
                        if (zF2 || objK2 == wz7Var) {
                            objK2 = new qa0(k36Var, wc0Var, (byte) 1);
                            z92Var2.g0(objK2);
                        }
                        ym7.a((z72) objK2, null, false, null, null, fl7.x, z92Var2, 1572864, 62);
                        z92Var2 = z92Var2;
                        z92Var2.p(false);
                    }
                    boolean zF3 = z92Var2.f(k36Var) | z92Var2.h(wc0Var);
                    Object objK3 = z92Var2.K();
                    if (zF3 || objK3 == wz7Var) {
                        objK3 = new qa0(k36Var, wc0Var, (byte) 2);
                        z92Var2.g0(objK3);
                    }
                    z92 z92Var3 = z92Var2;
                    ym7.a((z72) objK3, null, false, null, null, fl7.y, z92Var3, 1572864, 62);
                    z92Var3.p(true);
                    z92Var3.p(true);
                }
                break;
            default:
                zf2 zf2Var = (zf2) obj6;
                hf2 hf2Var = (hf2) obj5;
                y5 y5Var = (y5) obj4;
                z92 z92Var4 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var4.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var4.Q();
                } else {
                    lq3 lq3VarY0 = qt5.m(iq3.k, xf2.b, 1).y0(qt5.a);
                    gt0 gt0VarA3 = et0.a(ds3.c, lr0.y, z92Var4, 48);
                    int iHashCode5 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL5 = z92Var4.l();
                    lq3 lq3VarD4 = he.d0(z92Var4, lq3VarY0);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(wz7.p, z92Var4, gt0VarA3);
                    qu2.M(wz7.o, z92Var4, zl4VarL5);
                    qu2.M(wz7.q, z92Var4, Integer.valueOf(iHashCode5));
                    qu2.F(z92Var4);
                    qu2.M(wz7.n, z92Var4, lq3VarD4);
                    xf2.f(z2, z92Var4, 0);
                    xf2.e(zf2Var, hf2Var, y5Var.a == x5.k, z92Var4, 0);
                    z92Var4.p(true);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ kc0(boolean z, zf2 zf2Var, hf2 hf2Var, y5 y5Var) {
        this.l = z;
        this.m = zf2Var;
        this.n = hf2Var;
        this.o = y5Var;
    }
}
