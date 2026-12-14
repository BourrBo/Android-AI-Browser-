package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w50 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ tb3 l;

    public /* synthetic */ w50(tb3 tb3Var, byte b) {
        this.k = b;
        this.l = tb3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        tb3 tb3Var = this.l;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                o50 o50Var = (o50) ((nq2) tb3Var.c.getValue()).get(num.intValue());
                return o50Var != null ? Long.valueOf(o50Var.a) : num;
            case 1:
                jk1 jk1Var = (jk1) ((nq2) tb3Var.c.getValue()).get(num.intValue());
                return jk1Var != null ? Long.valueOf(jk1Var.a) : num;
            case 2:
                af2 af2Var = (af2) ((nq2) tb3Var.c.getValue()).get(num.intValue());
                return af2Var != null ? Long.valueOf(af2Var.a) : num;
            default:
                t7 t7Var = (t7) ((nq2) tb3Var.c.getValue()).get(num.intValue());
                return t7Var != null ? t7Var.b : num;
        }
    }
}
