package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qf0 implements zz2 {
    public static final qf0 a = new qf0();
    public static final kt4 b = new kt4("kotlin.Byte", gt4.c);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        heVar.B(((Number) obj).byteValue());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        return Byte.valueOf(t91Var.z());
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
