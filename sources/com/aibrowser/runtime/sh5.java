package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sh5 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ki5 l;
    public final /* synthetic */ lf5 m;

    public /* synthetic */ sh5(ki5 ki5Var, lf5 lf5Var, byte b) {
        this.k = b;
        this.l = ki5Var;
        this.m = lf5Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        lf5 lf5Var = this.m;
        ki5 ki5Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    bt7.G(ki5Var.c, lf5Var.h, qt5.a, z92Var, 384);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    lq3 lq3VarW = ds3.W(qt5.a, 14.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(i63.c0);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, gt0VarA);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    String strB = ao2.B(R.string.search_connectors_title, z92Var2);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).i, z92Var2, 0, 0, 131070);
                    mb6.b(ao2.B(R.string.search_connectors_disclosure, z92Var2), null, ((us0) z92Var2.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).l, z92Var2, 0, 0, 131066);
                    bt7.e(ki5Var, lf5Var, z92Var2, 8);
                    bt7.g(ki5Var, lf5Var, z92Var2, 8);
                    bt7.d(ki5Var, lf5Var, z92Var2, 8);
                    z92Var2.W(-1642524765);
                    Iterator it = ki5Var.z.iterator();
                    while (it.hasNext()) {
                        bt7.f((xf5) it.next(), lf5Var.D, lf5Var.F, lf5Var.G, z92Var2, 0);
                    }
                    z92Var2.p(false);
                    z92Var2.p(true);
                }
                break;
            case 2:
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    z92Var3.Q();
                } else {
                    bt7.m(ki5Var.w, lf5Var.h, z92Var3, 0);
                }
                break;
            case 3:
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    z92Var4.Q();
                } else {
                    mf5 mf5Var = ki5Var.l;
                    gi5 gi5Var = ki5Var.v;
                    bt7.t(mf5Var, gi5Var != null ? gi5Var.c : is0.n1(mf5.q), lf5Var.j, z92Var4, 0);
                }
                break;
            case 4:
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var5.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    z92Var5.Q();
                } else {
                    bt7.r(ki5Var.o, lf5Var.m, z92Var5, 0);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var6 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var6.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    z92Var6.Q();
                } else {
                    bt7.F(ki5Var.m, lf5Var.k, z92Var6, 0);
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var7 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var7.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    z92Var7.Q();
                } else {
                    bt7.z(ki5Var.n, lf5Var.l, z92Var7, 0);
                }
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var8 = (z92) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var8.N(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    z92Var8.Q();
                } else {
                    bt7.w(ki5Var.r, ki5Var.q, ki5Var.s, lf5Var.n, lf5Var.o, lf5Var.p, z92Var8, 0);
                }
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var9 = (z92) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var9.N(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    z92Var9.Q();
                } else {
                    bt7.K(ki5Var.t, lf5Var.q, lf5Var.r, z92Var9, 0);
                }
                break;
            default:
                z92 z92Var10 = (z92) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var10.N(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    z92Var10.Q();
                } else {
                    bt7.l(ki5Var.b, lf5Var.c, z92Var10, 0);
                }
                break;
        }
        return nm6Var;
    }
}
