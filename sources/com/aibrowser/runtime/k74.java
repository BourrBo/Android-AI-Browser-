package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class k74 implements p82 {
    public final /* synthetic */ o82 k;

    public k74(o82 o82Var) {
        this.k = o82Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
            this.k.invoke(z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
