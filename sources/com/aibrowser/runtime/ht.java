package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ht implements k82 {
    public final /* synthetic */ byte k = 2;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ ht(ot3 ot3Var, kw0 kw0Var, boolean z, k82 k82Var, k82 k82Var2, k82 k82Var3, uy5 uy5Var) {
        this.m = ot3Var;
        this.o = kw0Var;
        this.l = z;
        this.p = k82Var;
        this.q = k82Var2;
        this.r = k82Var3;
        this.n = uy5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.n;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        boolean z = this.l;
        Object obj6 = this.o;
        Object obj7 = this.m;
        switch (b) {
            case 0:
                o32 o32Var = (o32) obj5;
                ct ctVar = (ct) obj4;
                gr0 gr0Var = (gr0) obj3;
                z72 z72Var = (z72) obj2;
                um5 um5Var = (um5) obj;
                um5Var.getClass();
                sm5.g(um5Var, (String) obj7);
                um5Var.a(rm5.N, nm6Var);
                Boolean bool = (Boolean) ((ku3) obj6).getValue();
                bool.getClass();
                tm5 tm5Var = rm5.l;
                yz2[] yz2VarArr = sm5.a;
                yz2 yz2Var = yz2VarArr[4];
                tm5Var.getClass();
                um5Var.a(tm5Var, bool);
                sm5.i(um5Var, new an(""));
                sm5.k(um5Var, new an(""));
                if (!z) {
                    um5Var.a(rm5.j, nm6Var);
                }
                um5Var.a(gm5.b, new q2(null, new lt(z, o32Var, (byte) 0)));
                sm5.p(um5Var, new mt(z, ctVar));
                sm5.e(um5Var, new et(z, gr0Var, ctVar));
                sm5.d(um5Var, 7, new ft((byte) 0, z72Var, z));
                tm5 tm5Var2 = rm5.J;
                yz2 yz2Var2 = yz2VarArr[22];
                lj2 lj2Var = new lj2(7);
                tm5Var2.getClass();
                um5Var.a(tm5Var2, lj2Var);
                return nm6Var;
            case 1:
                xq5 xq5Var = (xq5) obj6;
                ac acVar = xq5Var.c;
                String str = (String) obj7;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                z72 z72Var2 = (z72) obj2;
                d31 d31Var = (d31) obj3;
                um5 um5Var2 = (um5) obj;
                if (z) {
                    qd2 qd2Var = new qd2(z72Var2, (byte) 2);
                    yz2[] yz2VarArr2 = sm5.a;
                    um5Var2.a(gm5.v, new q2(str, qd2Var));
                    yq5 yq5Var = (yq5) acVar.g.getValue();
                    yq5 yq5Var2 = yq5.m;
                    if (yq5Var == yq5Var2) {
                        um5Var2.a(gm5.t, new q2(str2, new f30(xq5Var, d31Var, xq5Var, (byte) 9)));
                    } else if (acVar.d().a.containsKey(yq5Var2)) {
                        um5Var2.a(gm5.u, new q2(str3, new m73(xq5Var, d31Var, (byte) 2)));
                    }
                }
                return nm6Var;
            default:
                ot3 ot3Var = (ot3) obj7;
                kw0 kw0Var = (kw0) obj6;
                k82 k82Var = (k82) obj5;
                k82 k82Var2 = (k82) obj4;
                k82 k82Var3 = (k82) obj3;
                rl rlVar = (rl) obj;
                float f = 0.0f;
                if (!((List) ((uy5) obj2).getValue()).contains(rlVar.a())) {
                    pt1 pt1Var = pt1.b;
                    gw1 gw1Var = gw1.b;
                    tt5 ut5Var = (tt5) k82Var3.A(rlVar);
                    if ((4 & 8) != 0) {
                        ut5Var = new ut5(nl.l);
                    }
                    return new t01(pt1Var, gw1Var, 0.0f, ut5Var);
                }
                String str4 = ((pv3) rlVar.a()).p;
                int iB = ot3Var.b(str4);
                if (iB >= 0) {
                    f = ot3Var.c[iB];
                } else {
                    ot3Var.d(str4, 0.0f);
                }
                if (!((pv3) rlVar.c()).p.equals(((pv3) rlVar.a()).p)) {
                    f = (((Boolean) kw0Var.c.getValue()).booleanValue() || z) ? f - 1.0f : f + 1.0f;
                }
                ot3Var.d(((pv3) rlVar.c()).p, f);
                return new t01((pt1) k82Var.A(rlVar), (gw1) k82Var2.A(rlVar), f, (tt5) k82Var3.A(rlVar));
        }
    }

    public /* synthetic */ ht(String str, boolean z, ku3 ku3Var, o32 o32Var, ct ctVar, gr0 gr0Var, z72 z72Var) {
        this.m = str;
        this.l = z;
        this.o = ku3Var;
        this.p = o32Var;
        this.q = ctVar;
        this.r = gr0Var;
        this.n = z72Var;
    }

    public /* synthetic */ ht(boolean z, xq5 xq5Var, String str, String str2, String str3, z72 z72Var, d31 d31Var) {
        this.l = z;
        this.o = xq5Var;
        this.m = str;
        this.p = str2;
        this.q = str3;
        this.n = z72Var;
        this.r = d31Var;
    }
}
