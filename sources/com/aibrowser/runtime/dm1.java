package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dm1 implements k82 {
    public final /* synthetic */ float k;
    public final /* synthetic */ i15 l;

    public /* synthetic */ dm1(float f, i15 i15Var) {
        this.k = f;
        this.l = i15Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean zA;
        qm1 qm1Var = (qm1) obj;
        boolean zA2 = bk8.a(qm1Var.R(), "waiting");
        boolean z = false;
        if (qm1Var.b0() == null) {
            zA = false;
        } else {
            c74 c74VarB0 = qm1Var.b0();
            c74VarB0.getClass();
            zA = sm1.a(c74VarB0, this.k);
        }
        i15 i15Var = this.l;
        if (i15Var.k || (zA2 && zA)) {
            z = true;
        }
        i15Var.k = z;
        return Boolean.valueOf(!z);
    }
}
