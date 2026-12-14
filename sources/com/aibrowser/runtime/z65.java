package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z65 extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ a75 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z65(a75 a75Var, byte b) {
        super(1);
        this.l = b;
        this.m = a75Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.l;
        a75 a75Var = this.m;
        switch (b) {
            case 0:
                return Double.valueOf(a75Var.n.b(et2.m(((Number) obj).doubleValue(), a75Var.e, a75Var.f)));
            default:
                return Double.valueOf(et2.m(a75Var.k.b(((Number) obj).doubleValue()), a75Var.e, a75Var.f));
        }
    }
}
