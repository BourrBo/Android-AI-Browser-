package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gg6 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ pg6 l;

    public /* synthetic */ gg6(pg6 pg6Var, byte b) {
        this.k = b;
        this.l = pg6Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        pg6 pg6Var = this.l;
        switch (b) {
            case 0:
                return Boolean.valueOf((qp2.o(pg6Var.d.getValue(), pg6Var.a.g()) && pg6Var.h.g() == Long.MIN_VALUE && !((Boolean) pg6Var.i.getValue()).booleanValue()) ? false : true);
            default:
                return Long.valueOf(pg6Var.b());
        }
    }
}
