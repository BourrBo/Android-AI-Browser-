package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n65 implements jo0 {
    public final k82 a;
    public final String b;

    public n65(String str, k82 k82Var) {
        this.a = k82Var;
        this.b = "must return ".concat(str);
    }

    @Override // com.aibrowser.runtime.jo0
    public final boolean a(es2 es2Var) {
        return qp2.o(es2Var.q, this.a.A(tf1.e(es2Var)));
    }

    @Override // com.aibrowser.runtime.jo0
    public final /* bridge */ String b(es2 es2Var) {
        return oc8.a(this, es2Var);
    }

    @Override // com.aibrowser.runtime.jo0
    public final String getDescription() {
        return this.b;
    }
}
