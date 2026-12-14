package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class br5 implements zz2 {
    public static final br5 a = new br5();
    public static final kt4 b = new kt4("kotlin.Short", gt4.i);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        heVar.R(((Number) obj).shortValue());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        return Short.valueOf(t91Var.B());
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
