package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t04 implements zz2 {
    public static final t04 a = new t04();
    public static final s04 b = s04.a;

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        ((Void) obj).getClass();
        throw new un5("'kotlin.Nothing' cannot be serialized");
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        throw new un5("'kotlin.Nothing' does not have instances");
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
