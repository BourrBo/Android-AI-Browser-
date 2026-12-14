package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ju implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ ju(kd2 kd2Var, l15 l15Var, l15 l15Var2, ra6 ra6Var, boolean z) {
        this.n = l15Var;
        this.o = ra6Var;
        this.m = kd2Var;
        this.p = l15Var2;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        int iG;
        int iG2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.p;
        Object obj4 = this.m;
        Object obj5 = this.o;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(24585);
                g85.e((up5) obj6, (qt) obj5, this.l, (no5) obj4, (k82) obj3, (z92) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(1);
                g85.c((hi3) obj6, this.l, (no5) obj4, (z72) obj5, (r82) obj3, (z92) obj, iZ2);
                break;
            default:
                l15 l15Var = (l15) obj6;
                ra6 ra6Var = (ra6) obj5;
                kd2 kd2Var = (kd2) obj4;
                l15 l15Var2 = (l15) obj3;
                l15Var.k = c34.f(l15Var.k, ((c34) obj2).a);
                rb6 rb6Var = ra6Var.b;
                bg6 bg6Var = ra6Var.a;
                pb6 pb6VarC = rb6Var.c();
                if (pb6VarC != null) {
                    hs3 hs3Var = pb6VarC.b;
                    ra6Var.C(kd2Var, c34.f(l15Var2.k, l15Var.k));
                    boolean z = this.l;
                    if (z) {
                        iG = hs3Var.g(ra6Var.o());
                    } else {
                        long j = bg6Var.d().n;
                        int i = zb6.c;
                        iG = (int) (j >> 32);
                    }
                    int i2 = iG;
                    if (z) {
                        long j2 = bg6Var.d().n;
                        int i3 = zb6.c;
                        iG2 = (int) (j2 & 4294967295L);
                    } else {
                        iG2 = hs3Var.g(ra6Var.o());
                    }
                    int i4 = iG2;
                    long j3 = bg6Var.d().n;
                    long jD = ra6Var.D(bg6Var.d(), i2, i4, z, lr0.N, false, false, new xd2(9));
                    if (zb6.d(j3) || !zb6.d(jD)) {
                        bg6Var.j(jD);
                    }
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ju(hi3 hi3Var, boolean z, no5 no5Var, z72 z72Var, r82 r82Var, int i) {
        this.n = hi3Var;
        this.l = z;
        this.m = no5Var;
        this.o = z72Var;
        this.p = r82Var;
    }

    public /* synthetic */ ju(up5 up5Var, qt qtVar, boolean z, no5 no5Var, k82 k82Var, int i) {
        this.n = up5Var;
        this.o = qtVar;
        this.l = z;
        this.m = no5Var;
        this.p = k82Var;
    }
}
