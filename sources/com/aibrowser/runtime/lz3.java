package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lz3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ qz3 l;

    public /* synthetic */ lz3(qz3 qz3Var, byte b) {
        this.k = b;
        this.l = qz3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        qz3 qz3Var = this.l;
        switch (b) {
            case 0:
                pl0 pl0Var = qz3Var.Z;
                pl0Var.getClass();
                qz3Var.S0(pl0Var, qz3Var.Y);
                break;
            default:
                qz3 qz3Var2 = qz3Var.G;
                if (qz3Var2 != null) {
                    qz3Var2.g1();
                }
                break;
        }
        return nm6Var;
    }
}
