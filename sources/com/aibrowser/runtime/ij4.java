package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ij4 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ List l;
    public final /* synthetic */ w82 m;

    public /* synthetic */ ij4(List list, w82 w82Var, byte b) {
        this.k = b;
        this.l = list;
        this.m = w82Var;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        wz7 wz7Var = dx0.a;
        List list = this.l;
        w82 w82Var = this.m;
        byte b2 = 2;
        byte b3 = 0;
        switch (b) {
            case 0:
                h83 h83Var = (h83) obj;
                int iIntValue = ((Number) obj2).intValue();
                z92 z92Var = (z92) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                k82 k82Var = (k82) w82Var;
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (z92Var.f(h83Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= z92Var.d(iIntValue) ? 32 : 16;
                }
                if (!z92Var.N(i & 1, (i & 147) != 146)) {
                    z92Var.Q();
                } else {
                    yb5 yb5Var = (yb5) list.get(iIntValue);
                    z92Var.W(984016314);
                    boolean zE = z92Var.e(yb5Var.a);
                    Object objK = z92Var.K();
                    if (zE || objK == wz7Var) {
                        objK = ip2.A(Boolean.FALSE);
                        z92Var.g0(objK);
                    }
                    ku3 ku3Var = (ku3) objK;
                    lq3 lq3VarY = ds3.Y(qt5.a, 0.0f, 8.0f, 1);
                    la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var, 0);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarY);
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
                    mb6.b(yb5Var.b, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).i, z92Var, 0, 0, 131070);
                    mb6.b(yb5Var.c, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    mb6.b(((Boolean) ku3Var.getValue()).booleanValue() ? yb5Var.d : "••••••••", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    z92Var.p(true);
                    boolean zF = z92Var.f(ku3Var);
                    Object objK2 = z92Var.K();
                    if (zF || objK2 == wz7Var) {
                        objK2 = new nz2(ku3Var, (byte) 11);
                        z92Var.g0(objK2);
                    }
                    y75.l((z72) objK2, null, false, null, null, null, ds3.e0(-2011123425, new o8(ku3Var, (byte) 3), z92Var), z92Var, 805306368, 510);
                    boolean zF2 = z92Var.f(k82Var) | z92Var.h(yb5Var);
                    Object objK3 = z92Var.K();
                    if (zF2 || objK3 == wz7Var) {
                        objK3 = new h2((byte) 22, k82Var, yb5Var, false);
                        z92Var.g0(objK3);
                    }
                    y75.l((z72) objK3, null, false, null, null, null, vl7.k, z92Var, 805306368, 510);
                    z92Var.p(true);
                    z92Var.p(false);
                }
                break;
            case 1:
                h83 h83Var2 = (h83) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                z92 z92Var2 = (z92) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                k82 k82Var2 = (k82) w82Var;
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (z92Var2.f(h83Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= z92Var2.d(iIntValue3) ? 32 : 16;
                }
                if (!z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
                    z92Var2.Q();
                } else {
                    yf2 yf2Var = (yf2) list.get(iIntValue3);
                    z92Var2.W(1888236777);
                    boolean zF3 = z92Var2.f(k82Var2) | z92Var2.f(yf2Var);
                    Object objK4 = z92Var2.K();
                    if (zF3 || objK4 == wz7Var) {
                        objK4 = new h2((byte) 10, k82Var2, yf2Var, false);
                        z92Var2.g0(objK4);
                    }
                    lq3 lq3VarM = qt5.m(iq3.k, 0.0f, 2);
                    zn1 zn1Var = ws0.a;
                    b91.d((z72) objK4, lq3VarM, false, null, t60.o(((us0) z92Var2.j(zn1Var)).G, z92Var2), null, t60.d(1.0f, ((us0) z92Var2.j(zn1Var)).B), ds3.e0(748151223, new o8(yf2Var, b2), z92Var2), z92Var2, 100663344, 172);
                    z92Var2.p(false);
                }
                break;
            default:
                h83 h83Var3 = (h83) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                z92 z92Var3 = (z92) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                o82 o82Var = (o82) w82Var;
                int i3 = (iIntValue6 & 6) == 0 ? iIntValue6 | (z92Var3.f(h83Var3) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= z92Var3.d(iIntValue5) ? 32 : 16;
                }
                if (!z92Var3.N(i3 & 1, (i3 & 147) != 146)) {
                    z92Var3.Q();
                } else {
                    zh6 zh6Var = (zh6) list.get(iIntValue5);
                    z92Var3.W(-339014614);
                    m9 m9Var = (m9) zh6Var.k;
                    String str = (String) zh6Var.l;
                    String str2 = (String) zh6Var.m;
                    boolean zF4 = z92Var3.f(o82Var) | z92Var3.d(m9Var.ordinal()) | z92Var3.f(str2);
                    Object objK5 = z92Var3.K();
                    if (zF4 || objK5 == wz7Var) {
                        objK5 = new r8(o82Var, m9Var, str2, b3);
                        z92Var3.g0(objK5);
                    }
                    lp0.f((z72) objK5, ds3.e0(-917663575, new s8(str, (byte) 0), z92Var3), null, false, null, null, null, null, z92Var3, 48);
                    z92Var3.p(false);
                }
                break;
        }
        return nm6Var;
    }
}
