package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q80 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q80(lq3 lq3Var, mv0 mv0Var, int i, int i2) {
        this.k = (byte) 3;
        this.m = lq3Var;
        this.n = mv0Var;
        this.l = i2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        String strC;
        z92 z92Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.n;
        boolean z = this.l;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rk7.e((s80) obj4, z, (z01) obj3, (z92) obj, hw2.z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                uc0.N((h55) obj4, z, (at5) obj3, (z92) obj, hw2.z(1));
                break;
            case 2:
                String str = (String) obj4;
                String str2 = (String) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var2.N(1 & iIntValue, (iIntValue & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    if (z) {
                        z92Var2.W(179177860);
                        strC = ao2.C(R.string.browser_external_body, new Object[]{str}, z92Var2);
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(179274704);
                        if (str2 == null) {
                            str2 = "";
                        }
                        strC = ao2.C(R.string.browser_external_unsupported, new Object[]{str2}, z92Var2);
                        z92Var2.p(false);
                    }
                    mb6.b(strC, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                qt7.a((lq3) obj4, (mv0) obj3, (z92) obj, hw2.z(49), z ? 1 : 0);
                break;
            case 4:
                ku3 ku3Var = (ku3) obj4;
                ku3 ku3Var2 = (ku3) obj3;
                z92 z92Var3 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var3.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    gt0 gt0VarA = et0.a(new pw(8.0f, new lw((byte) 0)), lr0.x, z92Var3, 6);
                    int iHashCode = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL = z92Var3.l();
                    lq3 lq3VarD0 = he.d0(z92Var3, iq3.k);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(i63.c0);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(wz7.p, z92Var3, gt0VarA);
                    qu2.M(wz7.o, z92Var3, zl4VarL);
                    qu2.M(wz7.q, z92Var3, Integer.valueOf(iHashCode));
                    qu2.F(z92Var3);
                    qu2.M(wz7.n, z92Var3, lq3VarD0);
                    mb6.b(ao2.B(R.string.settings_backup_passphrase_help, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                    String str3 = (String) ku3Var.getValue();
                    Object objK = z92Var3.K();
                    wz7 wz7Var = dx0.a;
                    if (objK == wz7Var) {
                        objK = new e8(ku3Var, (byte) 17);
                        z92Var3.g0(objK);
                    }
                    ao2.d(str3, (k82) objK, null, false, null, pj6.c, null, null, null, null, false, new nj4(), null, null, true, 0, 0, null, null, z92Var3, 1572912, 12582912, 8241084);
                    if (z) {
                        z92Var3.W(-435074659);
                        String str4 = (String) ku3Var2.getValue();
                        nj4 nj4Var = new nj4();
                        boolean z2 = ((String) ku3Var2.getValue()).length() > 0 && !qp2.o((String) ku3Var2.getValue(), (String) ku3Var.getValue());
                        Object objK2 = z92Var3.K();
                        if (objK2 == wz7Var) {
                            objK2 = new e8(ku3Var2, (byte) 18);
                            z92Var3.g0(objK2);
                        }
                        ao2.d(str4, (k82) objK2, null, false, null, pj6.d, null, null, null, null, z2, nj4Var, null, null, true, 0, 0, null, null, z92Var3, 1572912, 12582912, 8232892);
                        z92Var = z92Var3;
                        z92Var.p(false);
                    } else {
                        z92Var = z92Var3;
                        z92Var.W(-434583991);
                        z92Var.p(false);
                    }
                    mb6.b(ao2.B(R.string.settings_backup_exclusions, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 0, 0, 131070);
                    z92Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ds3.q((String) obj4, z, (k82) obj3, (z92) obj, hw2.z(385));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ q80(byte b, Object obj, Object obj2, boolean z) {
        this.k = b;
        this.l = z;
        this.m = obj;
        this.n = obj2;
    }

    public /* synthetic */ q80(Object obj, boolean z, Object obj2, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.l = z;
        this.n = obj2;
    }
}
