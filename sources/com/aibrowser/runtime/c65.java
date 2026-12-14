package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class c65 extends ft2 {
    public final ht2 o;

    public c65(ht2 ht2Var) {
        this.o = ht2Var;
    }

    @Override // com.aibrowser.runtime.ft2
    public final boolean m() {
        return false;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) throws ni1 {
        Object objK = l().K();
        boolean z = objK instanceof ku0;
        ht2 ht2Var = this.o;
        if (z) {
            ht2Var.resumeWith(et2.r(((ku0) objK).a));
        } else {
            ht2Var.resumeWith(t60.V(objK));
        }
    }
}
