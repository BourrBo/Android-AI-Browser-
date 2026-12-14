package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sf2 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ sf2(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        z72 z72Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarW = ds3.W(iq3Var, 20.0f);
                    la5 la5VarA = ka5.a(new pw(16.0f, new lw((byte) 0)), lr0.v, z92Var, 54);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
                    xw0.c.getClass();
                    z92Var.Z();
                    boolean z = z92Var.S;
                    xx0 xx0Var = i63.c0;
                    if (z) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var, la5VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var, numValueOf);
                    qu2.F(z92Var);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var, lq3VarD0);
                    y63 y63Var = new y63(1.0f, true);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iHashCode2 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL2 = z92Var.l();
                    lq3 lq3VarD1 = he.d0(z92Var, y63Var);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var, z92Var, gt0VarA);
                    qu2.M(tv0Var2, z92Var, zl4VarL2);
                    ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                    qu2.M(tv0Var4, z92Var, lq3VarD1);
                    String strB = ao2.B(R.string.home_foundation_title, z92Var);
                    Object objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = new t4((byte) 27);
                        z92Var.g0(objK);
                    }
                    lq3 lq3VarA = jm5.a(iq3Var, false, (k82) objK);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB, lq3VarA, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).g, z92Var, 0, 0, 131068);
                    mb6.b(ao2.B(R.string.home_foundation_body, z92Var), ds3.Z(iq3Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), ((us0) z92Var.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).j, z92Var, 48, 0, 131064);
                    z92Var.p(true);
                    y75.a(this.l, null, false, null, null, null, null, null, y75.v, z92Var, 805306368, 510);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ds3.t(z72Var, z92Var2, 0);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            default:
                cm3 cm3Var = (cm3) obj;
                vl3 vl3Var = (vl3) obj2;
                tz0 tz0Var = (tz0) obj3;
                float f = ((vk1) z72Var.a()).k;
                um4 um4VarF = vl3Var.F(tz0.a(tz0Var.a, 0, 0, uz0.f(tz0Var.a, vk1.b(f, Float.NaN) ? 0 : cm3Var.B0(f)), 0, 11));
                return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 6));
        }
    }
}
