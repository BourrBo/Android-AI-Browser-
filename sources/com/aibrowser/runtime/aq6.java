package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aq6 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bq6 l;

    public /* synthetic */ aq6(bq6 bq6Var, byte b) {
        this.k = b;
        this.l = bq6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bq6 bq6Var = this.l;
        switch (b) {
            case 0:
                bq6Var.d = true;
                bq6Var.f.a();
                return nm6Var;
            default:
                zm1 zm1Var = (zm1) obj;
                ed2 ed2Var = bq6Var.b;
                float f = bq6Var.k;
                float f2 = bq6Var.l;
                kr krVarR0 = zm1Var.r0();
                long jZ = krVarR0.z();
                krVarR0.v().e();
                try {
                    ((d45) krVarR0.l).s(f, f2, 0L);
                    ed2Var.a(zm1Var);
                    return nm6Var;
                } finally {
                    ps4.u(krVarR0, jZ);
                }
        }
    }
}
