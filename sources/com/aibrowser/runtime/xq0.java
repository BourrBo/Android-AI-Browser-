package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xq0 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ xq0(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        gt3 gt3Var;
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var.W(-756081143);
                pk2 pk2Var = (pk2) z92Var.j(lk2.a);
                if (pk2Var != null) {
                    z92Var.W(-1604682242);
                    z92Var.p(false);
                    gt3Var = null;
                } else {
                    z92Var.W(-1604549624);
                    Object objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new gt3();
                        z92Var.g0(objK);
                    }
                    gt3Var = (gt3) objK;
                    z92Var.p(false);
                }
                lq3 lq3VarV = qp2.v(iq3.k, gt3Var, pk2Var, true, null, this.l);
                z92Var.p(false);
                return lq3VarV;
            case 1:
                z92 z92Var2 = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarD0 = he.d0(z92Var2, iq3Var);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(i63.c0);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, la5VarA);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    y75.l(this.l, null, false, null, null, null, kl7.a, z92Var2, 805306368, 510);
                    String strB = ao2.B(R.string.extensions_title, z92Var2);
                    lq3 lq3VarZ = ds3.Z(iq3Var, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                    Object objK2 = z92Var2.K();
                    if (objK2 == wz7Var) {
                        objK2 = new vm0((byte) 16);
                        z92Var2.g0(objK2);
                    }
                    mb6.b(strB, jm5.a(lq3VarZ, false, (k82) objK2), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).e, z92Var2, 0, 0, 131068);
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            default:
                z92 z92Var3 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o73) obj).getClass();
                if (z92Var3.N(1 & iIntValue2, (iIntValue2 & 17) != 16)) {
                    ds3.t(this.l, z92Var3, 0);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
        }
    }
}
