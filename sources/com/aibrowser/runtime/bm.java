package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bm extends a53 implements z72 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm(Object obj, byte b) {
        super(0);
        this.l = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                rg6 rg6Var = (rg6) obj;
                Object objG = rg6Var.a.g();
                xs1 xs1Var = xs1.m;
                return Boolean.valueOf(objG == xs1Var && rg6Var.d.getValue() == xs1Var);
            default:
                return (nq5) obj;
        }
    }
}
