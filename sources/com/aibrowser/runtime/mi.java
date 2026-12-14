package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mi implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ z72 m;

    public /* synthetic */ mi(byte b, z72 z72Var, boolean z) {
        this.k = b;
        this.m = z72Var;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        boolean z = this.l;
        z72 z72Var = this.m;
        switch (b) {
            case 0:
                lq3 lq3Var = (lq3) obj;
                z92 z92Var = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var.W(-196777734);
                long j = ((dc6) z92Var.j(ec6.a)).a;
                boolean zE = z92Var.e(j) | z92Var.f(z72Var) | z92Var.g(z);
                Object objK = z92Var.K();
                if (zE || objK == dx0.a) {
                    objK = new ni(j, z72Var, z);
                    z92Var.g0(objK);
                }
                lq3 lq3VarI = qp2.I(lq3Var, (k82) objK);
                z92Var.p(false);
                return lq3VarI;
            default:
                b8 b8Var = (b8) z72Var;
                z92 z92Var2 = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    y75.l(b8Var, null, false, null, null, null, ds3.e0(907156843, new cu((byte) 2, z), z92Var2), z92Var2, 805306368, 510);
                } else {
                    z92Var2.Q();
                }
                return nm6.a;
        }
    }
}
