package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gi implements k82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ gi(z72 z72Var, boolean z, xf xfVar, g50 g50Var) {
        this.m = z72Var;
        this.l = z;
        this.n = xfVar;
        this.o = g50Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        boolean z = this.l;
        switch (b) {
            case 0:
                xf xfVar = (xf) obj3;
                g50 g50Var = (g50) obj2;
                k63 k63Var = (k63) obj;
                k63Var.b();
                rl0 rl0Var = k63Var.k;
                if (((Boolean) ((z72) obj4).a()).booleanValue()) {
                    if (z) {
                        long jC0 = rl0Var.C0();
                        kr krVar = rl0Var.l;
                        long jZ = krVar.z();
                        krVar.v().e();
                        try {
                            ((d45) krVar.l).s(-1.0f, 1.0f, jC0);
                            zm1.t(k63Var, xfVar, g50Var);
                        } finally {
                            ps4.u(krVar, jZ);
                        }
                    } else {
                        zm1.t(k63Var, xfVar, g50Var);
                    }
                }
                return nm6Var;
            default:
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                ya3.M(ya3Var, new mv0(-1484851226, true, new kc0(z, (zf2) obj4, (hf2) obj3, (y5) obj2)));
                return nm6Var;
        }
    }

    public /* synthetic */ gi(boolean z, zf2 zf2Var, hf2 hf2Var, y5 y5Var) {
        this.l = z;
        this.m = zf2Var;
        this.n = hf2Var;
        this.o = y5Var;
    }
}
