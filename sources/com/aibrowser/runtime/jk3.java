package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jk3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ uy5 l;

    public /* synthetic */ jk3(uy5 uy5Var, byte b) {
        this.k = b;
        this.l = uy5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        boolean z = false;
        uy5 uy5Var = this.l;
        switch (b) {
            case 0:
                lv lvVar = (lv) uy5Var.getValue();
                if (lvVar.b && !qp2.o(lvVar.c, cv.a)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Boolean.valueOf(((Number) uy5Var.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) uy5Var.getValue()).floatValue() > 0.0f);
        }
    }
}
