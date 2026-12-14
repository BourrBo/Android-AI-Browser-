package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mv implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ mv(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        Object objG;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                ((tv) obj2).g();
                return nm6Var;
            case 1:
                o61 o61Var = (o61) obj2;
                return ((o61Var.q.b() instanceof gz1) || (objG = o61Var.g(true, g11Var)) != e31.k) ? nm6Var : objG;
            case 2:
                ((m15) obj2).k = obj;
                throw new h(this);
            default:
                ((kr3) obj2).m.h(((Number) obj).floatValue());
                return nm6Var;
        }
    }
}
