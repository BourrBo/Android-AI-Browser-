package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ta3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ va3 l;

    public /* synthetic */ ta3(va3 va3Var, byte b) {
        this.k = b;
        this.l = va3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        va3 va3Var = this.l;
        switch (b) {
            case 0:
                return Float.valueOf(va3Var.z.b());
            case 1:
                return Float.valueOf(va3Var.z.d());
            default:
                return Float.valueOf(va3Var.z.a() - va3Var.z.c());
        }
    }
}
