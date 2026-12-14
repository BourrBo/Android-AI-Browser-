package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l10 extends dr8 {
    public pq3 a;

    public l10(pq3 pq3Var) {
        this.a = pq3Var;
    }

    @Override // com.aibrowser.runtime.dr8
    public final boolean a(mq3 mq3Var) {
        ((qq3) this.a).getClass();
        return mq3Var == ac1.a;
    }

    @Override // com.aibrowser.runtime.dr8
    public final Object b(mq3 mq3Var) {
        ((qq3) this.a).getClass();
        if (mq3Var != ac1.a) {
            rl2.b("Check failed.");
        }
        return ((qq3) this.a).Y.getValue();
    }

    public final void c(pq3 pq3Var) {
        this.a = pq3Var;
    }
}
