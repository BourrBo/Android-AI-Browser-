package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class we implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ku3 l;

    public /* synthetic */ we(ku3 ku3Var, byte b) {
        this.k = b;
        this.l = ku3Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0157  */
    /* JADX WARN: Code duplicated, block: B:36:0x017a  */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        float fMin;
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        iq3 iq3Var = iq3.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(1 & iIntValue, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    Object objK = z92Var.K();
                    if (objK == wz7Var) {
                        objK = new w1((byte) 12);
                        z92Var.g0(objK);
                    }
                    t68.b(jm5.a(iq3Var, false, (k82) objK), (o82) ku3Var.getValue(), z92Var, 0);
                }
                break;
            case 1:
                zn2 zn2Var = (zn2) obj;
                zn2 zn2Var2 = (zn2) obj2;
                int i = zn2Var2.a;
                int i2 = zn2Var2.d;
                int i3 = zn2Var2.c;
                int i4 = zn2Var2.b;
                int i5 = zn2Var.c;
                int i6 = zn2Var.b;
                int i7 = zn2Var.d;
                int i8 = zn2Var.a;
                float fMin2 = 1.0f;
                if (i >= i5) {
                    fMin = 0.0f;
                } else if (i3 <= i8) {
                    fMin = 1.0f;
                } else if (zn2Var2.c() == 0) {
                    fMin = 0.0f;
                } else {
                    fMin = (((Math.min(zn2Var.c, i3) + Math.max(i8, i)) / 2) - i) / zn2Var2.c();
                }
                if (i4 >= i7) {
                    fMin2 = 0.0f;
                } else if (i2 > i6) {
                    if (zn2Var2.b() == 0) {
                        fMin2 = 0.0f;
                    } else {
                        fMin2 = (((Math.min(i7, i2) + Math.max(i6, i4)) / 2) - i4) / zn2Var2.b();
                    }
                }
                ku3Var.setValue(new wf6(qu2.f(fMin, fMin2)));
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, iq3Var);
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
                    mb6.b(ao2.B(R.string.settings_clear_browsing_data_confirmation, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                    String strB = ao2.B(R.string.settings_clear_site_data_and_cache, z92Var2);
                    boolean z = ((cd0) ku3Var.getValue()).a;
                    Object objK2 = z92Var2.K();
                    if (objK2 == wz7Var) {
                        objK2 = new e8(ku3Var, (byte) 20);
                        z92Var2.g0(objK2);
                    }
                    ds3.q(strB, z, (k82) objK2, z92Var2, 384);
                    String strB2 = ao2.B(R.string.settings_clear_history, z92Var2);
                    boolean z2 = ((cd0) ku3Var.getValue()).b;
                    Object objK3 = z92Var2.K();
                    if (objK3 == wz7Var) {
                        objK3 = new e8(ku3Var, (byte) 21);
                        z92Var2.g0(objK3);
                    }
                    ds3.q(strB2, z2, (k82) objK3, z92Var2, 384);
                    String strB3 = ao2.B(R.string.settings_clear_search_history, z92Var2);
                    boolean z3 = ((cd0) ku3Var.getValue()).c;
                    Object objK4 = z92Var2.K();
                    if (objK4 == wz7Var) {
                        objK4 = new e8(ku3Var, (byte) 22);
                        z92Var2.g0(objK4);
                    }
                    ds3.q(strB3, z3, (k82) objK4, z92Var2, 384);
                    mb6.b(ao2.B(R.string.settings_clear_preserved_data, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                    z92Var2.p(true);
                }
                break;
        }
        return nm6Var;
    }
}
