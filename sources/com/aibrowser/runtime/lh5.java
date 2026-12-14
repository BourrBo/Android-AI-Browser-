package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lh5 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ t7 l;

    public /* synthetic */ lh5(t7 t7Var, byte b) {
        this.k = b;
        this.l = t7Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        boolean z;
        nm6 nm6Var;
        z92 z92Var;
        int i;
        z92 z92Var2;
        byte b = this.k;
        iq3 iq3Var = iq3.k;
        vj8 vj8Var = r01.a;
        nm6 nm6Var2 = nm6.a;
        xx0 xx0Var = i63.c0;
        t7 t7Var = this.l;
        switch (b) {
            case 0:
                String str = t7Var.c;
                String str2 = t7Var.a;
                z92 z92Var3 = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var3.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var3.Q();
                } else {
                    lq3 lq3VarW = ds3.W(qt5.a, 14.0f);
                    la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var3, 0);
                    int iHashCode = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL = z92Var3.l();
                    lq3 lq3VarD0 = he.d0(z92Var3, lq3VarW);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var3, la5VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var3, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var3, numValueOf);
                    qu2.F(z92Var3);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var3, lq3VarD0);
                    y63 y63Var = new y63(1.0f, true);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var3, 0);
                    int iHashCode2 = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL2 = z92Var3.l();
                    lq3 lq3VarD1 = he.d0(z92Var3, y63Var);
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(tv0Var, z92Var3, gt0VarA);
                    qu2.M(tv0Var2, z92Var3, zl4VarL2);
                    ps4.t(iHashCode2, z92Var3, tv0Var3, z92Var3);
                    qu2.M(tv0Var4, z92Var3, lq3VarD1);
                    String strO = t7Var.j;
                    if (strO == null) {
                        strO = bt7.O(t7Var);
                    }
                    String str3 = strO;
                    zn1 zn1Var = bl6.a;
                    mb6.b(str3, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).n, z92Var3, 0, 0, 131070);
                    jc6 jc6Var = ((zk6) z92Var3.j(zn1Var)).h;
                    iq3 iq3Var2 = iq3.k;
                    mb6.b(str2, ds3.Z(iq3Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 2, false, 3, 0, jc6Var, z92Var3, 48, 24960, 110588);
                    bt7.o(t7Var, z92Var3, 0);
                    if (j06.o0(str)) {
                        z = false;
                        z92Var3.W(-1049789497);
                        z92Var3.p(false);
                    } else {
                        z92Var3.W(-1050025500);
                        mb6.b(str, ds3.Z(iq3Var2, 0.0f, 6.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 2, false, 3, 0, null, z92Var3, 48, 24960, 241660);
                        z = false;
                        z92Var3.p(false);
                    }
                    z92Var3.p(true);
                    String str4 = t7Var.e;
                    if (str4 == null) {
                        z92Var3.W(79804557);
                        z92Var3.p(z);
                    } else {
                        z92Var3.W(79804558);
                        vp2.a(z92Var3, qt5.l(12.0f));
                        bv7.a(str4, ao2.C(R.string.search_result_thumbnail, new Object[]{str2}, z92Var3), qt5.i(iq3Var2, 112.0f, 96.0f), vj8Var, z92Var3);
                        z92Var3.p(false);
                    }
                    z92Var3.p(true);
                }
                break;
            case 1:
                String str5 = t7Var.a;
                z92 z92Var4 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var4.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var4.Q();
                } else {
                    mw mwVar = ds3.c;
                    v30 v30Var = lr0.x;
                    gt0 gt0VarA2 = et0.a(mwVar, v30Var, z92Var4, 0);
                    int iHashCode3 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL3 = z92Var4.l();
                    lq3 lq3VarD2 = he.d0(z92Var4, iq3Var);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    tv0 tv0Var5 = wz7.p;
                    qu2.M(tv0Var5, z92Var4, gt0VarA2);
                    tv0 tv0Var6 = wz7.o;
                    qu2.M(tv0Var6, z92Var4, zl4VarL3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    tv0 tv0Var7 = wz7.q;
                    qu2.M(tv0Var7, z92Var4, numValueOf2);
                    qu2.F(z92Var4);
                    tv0 tv0Var8 = wz7.n;
                    qu2.M(tv0Var8, z92Var4, lq3VarD2);
                    String str6 = t7Var.e;
                    if (str6 == null) {
                        z92Var4.W(-239785082);
                        z92Var4.p(false);
                        nm6Var = null;
                    } else {
                        z92Var4.W(-239785081);
                        bv7.a(str6, ao2.C(R.string.search_result_thumbnail, new Object[]{str5}, z92Var4), hz6.a(qt5.a), vj8Var, z92Var4);
                        z92Var4.p(false);
                        nm6Var = nm6Var2;
                    }
                    if (nm6Var == null) {
                        z92Var4.W(1793391415);
                        lq3 lq3VarA = hz6.a(qt5.a);
                        am3 am3VarC = g70.c(lr0.p, false);
                        int iHashCode4 = Long.hashCode(z92Var4.T);
                        zl4 zl4VarL4 = z92Var4.l();
                        lq3 lq3VarD3 = he.d0(z92Var4, lq3VarA);
                        z92Var4.Z();
                        if (z92Var4.S) {
                            z92Var4.k(xx0Var);
                        } else {
                            z92Var4.j0();
                        }
                        qu2.M(tv0Var5, z92Var4, am3VarC);
                        qu2.M(tv0Var6, z92Var4, zl4VarL4);
                        ps4.t(iHashCode4, z92Var4, tv0Var7, z92Var4);
                        qu2.M(tv0Var8, z92Var4, lq3VarD3);
                        mb6.b(ao2.B(R.string.search_image_unavailable, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var4.j(bl6.a)).n, z92Var4, 0, 0, 131070);
                        z92Var = z92Var4;
                        z92Var.p(true);
                        i = 0;
                        z92Var.p(false);
                    } else {
                        z92Var = z92Var4;
                        i = 0;
                        z92Var.W(1793379883);
                        z92Var.p(false);
                    }
                    lq3 lq3VarW2 = ds3.W(qt5.a, 10.0f);
                    gt0 gt0VarA3 = et0.a(mwVar, v30Var, z92Var, i);
                    int iHashCode5 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL5 = z92Var.l();
                    lq3 lq3VarD4 = he.d0(z92Var, lq3VarW2);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var5, z92Var, gt0VarA3);
                    qu2.M(tv0Var6, z92Var, zl4VarL5);
                    ps4.t(iHashCode5, z92Var, tv0Var7, z92Var);
                    qu2.M(tv0Var8, z92Var, lq3VarD4);
                    zn1 zn1Var2 = bl6.a;
                    mb6.b(str5, null, 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((zk6) z92Var.j(zn1Var2)).i, z92Var, 0, 24960, 110590);
                    String strO2 = t7Var.i;
                    if (strO2 == null) {
                        strO2 = bt7.O(t7Var);
                    }
                    mb6.b(strO2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var.j(zn1Var2)).o, z92Var, 0, 24960, 110590);
                    z92Var.p(true);
                    z92Var.p(true);
                }
                break;
            case 2:
                String str7 = t7Var.c;
                z92 z92Var5 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var5.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    z92Var5.Q();
                } else {
                    lq3 lq3VarW3 = ds3.W(qt5.a, 16.0f);
                    gt0 gt0VarA4 = et0.a(ds3.c, lr0.x, z92Var5, 0);
                    int iHashCode6 = Long.hashCode(z92Var5.T);
                    zl4 zl4VarL6 = z92Var5.l();
                    lq3 lq3VarD5 = he.d0(z92Var5, lq3VarW3);
                    xw0.c.getClass();
                    z92Var5.Z();
                    if (z92Var5.S) {
                        z92Var5.k(xx0Var);
                    } else {
                        z92Var5.j0();
                    }
                    qu2.M(wz7.p, z92Var5, gt0VarA4);
                    qu2.M(wz7.o, z92Var5, zl4VarL6);
                    qu2.M(wz7.q, z92Var5, Integer.valueOf(iHashCode6));
                    qu2.F(z92Var5);
                    qu2.M(wz7.n, z92Var5, lq3VarD5);
                    mb6.b(t7Var.a, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var5.j(bl6.a)).h, z92Var5, 0, 0, 131070);
                    bt7.p(t7Var, z92Var5, 0);
                    if (j06.o0(str7)) {
                        z92Var5.W(-1484144648);
                    } else {
                        z92Var5.W(-186424857);
                        mb6.b(str7, ds3.Z(iq3.k, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var5, 48, 0, 262140);
                    }
                    z92Var5.p(false);
                    bt7.q(t7Var.d, z92Var5, 0);
                    z92Var5.p(true);
                }
                break;
            default:
                String str8 = t7Var.a;
                z92 z92Var6 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var6.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    z92Var6.Q();
                } else {
                    lq3 lq3VarW4 = ds3.W(qt5.a, 12.0f);
                    la5 la5VarA2 = ka5.a(ds3.a, lr0.v, z92Var6, 48);
                    int iHashCode7 = Long.hashCode(z92Var6.T);
                    zl4 zl4VarL7 = z92Var6.l();
                    lq3 lq3VarD6 = he.d0(z92Var6, lq3VarW4);
                    xw0.c.getClass();
                    z92Var6.Z();
                    if (z92Var6.S) {
                        z92Var6.k(xx0Var);
                    } else {
                        z92Var6.j0();
                    }
                    tv0 tv0Var9 = wz7.p;
                    qu2.M(tv0Var9, z92Var6, la5VarA2);
                    tv0 tv0Var10 = wz7.o;
                    qu2.M(tv0Var10, z92Var6, zl4VarL7);
                    Integer numValueOf3 = Integer.valueOf(iHashCode7);
                    tv0 tv0Var11 = wz7.q;
                    qu2.M(tv0Var11, z92Var6, numValueOf3);
                    qu2.F(z92Var6);
                    tv0 tv0Var12 = wz7.n;
                    qu2.M(tv0Var12, z92Var6, lq3VarD6);
                    lq3 lq3VarI = qt5.i(iq3Var, 152.0f, 92.0f);
                    am3 am3VarC2 = g70.c(lr0.t, false);
                    int iHashCode8 = Long.hashCode(z92Var6.T);
                    zl4 zl4VarL8 = z92Var6.l();
                    lq3 lq3VarD7 = he.d0(z92Var6, lq3VarI);
                    z92Var6.Z();
                    if (z92Var6.S) {
                        z92Var6.k(xx0Var);
                    } else {
                        z92Var6.j0();
                    }
                    qu2.M(tv0Var9, z92Var6, am3VarC2);
                    qu2.M(tv0Var10, z92Var6, zl4VarL8);
                    ps4.t(iHashCode8, z92Var6, tv0Var11, z92Var6);
                    qu2.M(tv0Var12, z92Var6, lq3VarD7);
                    String str9 = t7Var.e;
                    if (str9 == null) {
                        z92Var6.W(598353548);
                        z92Var6.p(false);
                    } else {
                        z92Var6.W(598353549);
                        bv7.a(str9, ao2.C(R.string.search_result_thumbnail, new Object[]{str8}, z92Var6), qt5.c, vj8Var, z92Var6);
                        z92Var6.p(false);
                    }
                    Long l = t7Var.h;
                    if (l == null) {
                        z92Var6.W(598748023);
                        z92Var6.p(false);
                        z92Var2 = z92Var6;
                    } else {
                        z92Var6.W(598748024);
                        long jLongValue = l.longValue();
                        long j = jLongValue / 3600;
                        long j2 = (jLongValue % 3600) / 60;
                        long j3 = jLongValue % 60;
                        String str10 = j > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
                        mb6.b(str10, ds3.W(iq3Var, 6.0f), 0L, 0L, k52.p, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var6.j(bl6.a)).o, z92Var6, 1572912, 0, 131004);
                        z92Var2 = z92Var6;
                        z92Var2.p(false);
                    }
                    z92Var2.p(true);
                    lq3 lq3VarZ = ds3.Z(new y63(1.0f, true), 12.0f, 0.0f, 0.0f, 0.0f, 14);
                    gt0 gt0VarA5 = et0.a(ds3.c, lr0.x, z92Var2, 0);
                    int iHashCode9 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL9 = z92Var2.l();
                    lq3 lq3VarD8 = he.d0(z92Var2, lq3VarZ);
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(tv0Var9, z92Var2, gt0VarA5);
                    qu2.M(tv0Var10, z92Var2, zl4VarL9);
                    ps4.t(iHashCode9, z92Var2, tv0Var11, z92Var2);
                    qu2.M(tv0Var12, z92Var2, lq3VarD8);
                    zn1 zn1Var3 = bl6.a;
                    mb6.b(str8, null, 0L, 0L, null, 0L, null, 0L, 2, false, 3, 0, ((zk6) z92Var2.j(zn1Var3)).h, z92Var2, 0, 24960, 110590);
                    bt7.o(t7Var, z92Var2, 0);
                    String strO3 = t7Var.j;
                    if (strO3 == null) {
                        strO3 = bt7.O(t7Var);
                    }
                    mb6.b(strO3, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var3)).o, z92Var2, 0, 0, 131070);
                    z92Var2.p(true);
                    z92Var2.p(true);
                }
                break;
        }
        return nm6Var2;
    }
}
