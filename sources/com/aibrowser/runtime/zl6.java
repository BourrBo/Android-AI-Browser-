package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zl6 implements zz2 {
    public static final zl6 a = new zl6();
    public static final nl2 b = kl8.a(br5.a, "com.aibrowser.runtime.vl6");

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        heVar.H(b).R(((vl6) obj).k);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        return new vl6(t91Var.f(b).B());
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
