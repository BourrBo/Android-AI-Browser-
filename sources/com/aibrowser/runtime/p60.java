package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p60 implements o82 {
    public final /* synthetic */ float k;
    public final /* synthetic */ float l;

    public p60(float f, float f2) {
        this.k = f;
        this.l = f2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            g70.a(qt5.i(iq3.k, this.k, this.l), z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
