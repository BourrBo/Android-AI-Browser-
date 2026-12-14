package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qq6 extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ rq6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qq6(rq6 rq6Var, byte b) {
        super(1);
        this.l = b;
        this.m = rq6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        long j;
        byte b = this.l;
        rq6 rq6Var = this.m;
        switch (b) {
            case 0:
                kg6 kg6Var = (kg6) obj;
                xs1 xs1Var = xs1.k;
                xs1 xs1Var2 = xs1.l;
                if (kg6Var.b(xs1Var, xs1Var2)) {
                    qg6 qg6Var = rq6Var.z.a;
                    return jt1.c;
                }
                if (!kg6Var.b(xs1Var2, xs1.m)) {
                    return jt1.c;
                }
                qg6 qg6Var2 = rq6Var.A.a;
                return jt1.c;
            default:
                int iOrdinal = ((xs1) obj).ordinal();
                if (iOrdinal == 0) {
                    qg6 qg6Var3 = rq6Var.z.a;
                    j = ps0.f;
                } else if (iOrdinal == 1) {
                    qg6 qg6Var4 = rq6Var.z.a;
                    qg6 qg6Var5 = rq6Var.A.a;
                    j = ps0.f;
                } else {
                    if (iOrdinal != 2) {
                        bv1.p();
                        return null;
                    }
                    qg6 qg6Var6 = rq6Var.A.a;
                    j = rq6Var.B.e;
                }
                return new ps0(j);
        }
    }
}
