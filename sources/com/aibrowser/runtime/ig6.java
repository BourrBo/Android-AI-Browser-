package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ig6 {
    public final ji6 a;
    public final hi4 b = ip2.A(null);
    public final /* synthetic */ pg6 c;

    public ig6(pg6 pg6Var, ji6 ji6Var, String str) {
        this.c = pg6Var;
        this.a = ji6Var;
    }

    public final hg6 a(k82 k82Var, Object obj, tm tmVar, k82 k82Var2) {
        hi4 hi4Var = this.b;
        hg6 hg6Var = (hg6) hi4Var.getValue();
        pg6 pg6Var = this.c;
        if (hg6Var == null) {
            Object objA = k82Var2.A(pg6Var.a.g());
            Object objA2 = k82Var2.A(pg6Var.a.g());
            ji6 ji6Var = this.a;
            tm tmVar2 = (tm) ji6Var.a.A(objA2);
            tmVar2.d();
            mg6 mg6Var = new mg6(pg6Var, objA, tmVar2, ji6Var);
            hg6Var = new hg6(this, mg6Var, k82Var, k82Var2);
            hi4Var.setValue(hg6Var);
            pg6Var.j.add(mg6Var);
        }
        hg6Var.m = k82Var2;
        hg6Var.l = k82Var;
        hg6Var.a(pg6Var.f(), obj, tmVar);
        return hg6Var;
    }
}
