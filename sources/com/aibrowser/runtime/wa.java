package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wa implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ mv0 m;

    public /* synthetic */ wa(o82 o82Var, mv0 mv0Var, byte b) {
        this.k = b;
        this.l = o82Var;
        this.m = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        mv0 mv0Var = this.m;
        o82 o82Var = this.l;
        byte b2 = 0;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    if (o82Var == null) {
                        z92Var.W(-1102039173);
                    } else {
                        z92Var.W(795734342);
                        o82Var.invoke(z92Var, 0);
                    }
                    z92Var.p(false);
                    mv0Var.invoke(z92Var, 0);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    ue4 ue4Var = ya.a;
                    ya.b(ds3.e0(-459506658, new wa(o82Var, mv0Var, b2), z92Var2), z92Var2, 438);
                }
                break;
            default:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    lq3 lq3VarZ = ds3.Z(ma5.a(1.0f), o82Var != null ? 12.0f : 0.0f, 0.0f, 0.0f, 0.0f, 10);
                    am3 am3VarC = g70.c(lr0.l, false);
                    int iB = y75.B(z92Var3);
                    zl4 zl4VarL = z92Var3.l();
                    lq3 lq3VarD0 = he.d0(z92Var3, lq3VarZ);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(i63.c0);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(wz7.p, z92Var3, am3VarC);
                    qu2.M(wz7.o, z92Var3, zl4VarL);
                    tv0 tv0Var = wz7.q;
                    if (z92Var3.S || !qp2.o(z92Var3.K(), Integer.valueOf(iB))) {
                        ps4.s(iB, z92Var3, iB, tv0Var);
                    }
                    qu2.M(wz7.n, z92Var3, lq3VarD0);
                    mv0Var.invoke(z92Var3, 0);
                    z92Var3.p(true);
                }
                break;
        }
        return nm6Var;
    }
}
