package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ul5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ wc1 l;
    public final /* synthetic */ ku3 m;

    public /* synthetic */ ul5(wc1 wc1Var, ku3 ku3Var, byte b) {
        this.k = b;
        this.l = wc1Var;
        this.m = ku3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.m;
        wc1 wc1Var = this.l;
        switch (b) {
            case 0:
                return zj3.a(new i8((z72) obj, (byte) 8), new ul5(wc1Var, ku3Var, (byte) 1));
            case 1:
                yk1 yk1Var = (yk1) obj;
                int iB0 = wc1Var.B0(yk1.b(yk1Var.a));
                ku3Var.setValue(new eo2((((long) wc1Var.B0(yk1.a(yk1Var.a))) & 4294967295L) | (((long) iB0) << 32)));
                return nm6Var;
            case 2:
                return zj3.a(new i8((z72) obj, (byte) 10), new ul5(wc1Var, ku3Var, (byte) 3));
            default:
                yk1 yk1Var2 = (yk1) obj;
                int iB1 = wc1Var.B0(yk1.b(yk1Var2.a));
                ku3Var.setValue(new eo2((((long) wc1Var.B0(yk1.a(yk1Var2.a))) & 4294967295L) | (((long) iB1) << 32)));
                return nm6Var;
        }
    }
}
