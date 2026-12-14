package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n33 implements jg1 {
    public final x25 k;

    public n33(x25 x25Var, qr4 qr4Var, ig1 ig1Var) {
        this.k = x25Var;
    }

    @Override // com.aibrowser.runtime.jg1
    public final String m() {
        return l8.j(new StringBuilder("Class '"), p15.a(this.k.a).a().a.a, '\'');
    }

    public final String toString() {
        return n33.class.getSimpleName() + ": " + this.k;
    }
}
