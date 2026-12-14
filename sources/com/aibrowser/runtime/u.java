package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zq0 l;

    public /* synthetic */ u(zq0 zq0Var, byte b) {
        this.k = b;
        this.l = zq0Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        hc1 hc1Var;
        byte b = this.k;
        zq0 zq0Var = this.l;
        switch (b) {
            case 0:
                pk2 pk2Var = (pk2) t60.s(zq0Var, lk2.a);
                if (pk2Var == null) {
                    ul2.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + pk2Var);
                }
                pk2 pk2Var2 = zq0Var.I;
                zq0Var.I = pk2Var;
                if (pk2Var2 != null && !qp2.o(pk2Var, pk2Var2) && ((hc1Var = zq0Var.L) != null || !zq0Var.S)) {
                    if (hc1Var != null) {
                        zq0Var.f1(hc1Var);
                    }
                    zq0Var.L = null;
                    zq0Var.m1();
                }
                return nm6.a;
            default:
                zq0Var.n1();
                return Boolean.TRUE;
        }
    }
}
