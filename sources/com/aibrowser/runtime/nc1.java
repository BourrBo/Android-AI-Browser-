package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nc1 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ pc1 l;

    public /* synthetic */ nc1(pc1 pc1Var, byte b) {
        this.k = b;
        this.l = pc1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        pc1 pc1Var = this.l;
        switch (b) {
            case 0:
                f75 f75Var = (f75) t60.s(pc1Var, i75.a);
                bi biVar = pc1Var.E;
                if (f75Var == null) {
                    if (biVar != null) {
                        pc1Var.f1(biVar);
                    }
                    pc1Var.E = null;
                } else if (biVar == null) {
                    oc1 oc1Var = new oc1(pc1Var);
                    nc1 nc1Var = new nc1(pc1Var, (byte) 1);
                    gt3 gt3Var = pc1Var.A;
                    boolean z = pc1Var.B;
                    float f = pc1Var.C;
                    fi6 fi6Var = j75.a;
                    bi biVar2 = new bi(gt3Var, z, f, oc1Var, nc1Var);
                    pc1Var.e1(biVar2);
                    pc1Var.E = biVar2;
                }
                return nm6.a;
            default:
                return ds3.n;
        }
    }
}
