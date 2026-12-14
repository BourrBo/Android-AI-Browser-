package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yi3 implements zz2 {
    public static final yi3 a = new yi3();
    public static final kt4 b = new kt4("kotlin.Long", gt4.h);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        heVar.L(((Number) obj).longValue());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        return Long.valueOf(t91Var.p());
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
