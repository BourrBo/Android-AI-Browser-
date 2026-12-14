package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wl5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ xl5 l;

    public /* synthetic */ wl5(xl5 xl5Var, byte b) {
        this.k = b;
        this.l = xl5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        xl5 xl5Var = this.l;
        switch (b) {
            case 0:
                return Long.valueOf(xl5Var.B);
            case 1:
                return (o53) xl5Var.C.a();
            case 2:
                return Long.valueOf(xl5Var.B);
            default:
                return (o53) xl5Var.C.a();
        }
    }
}
