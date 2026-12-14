package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wu2 implements zz2 {
    public static final wu2 a = new wu2();
    public static final pn5 b = hq2.l("com.aibrowser.runtime.uu2", sn5.b, new nn5[0]);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        ((uu2) obj).getClass();
        om8.b(heVar);
        heVar.N();
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        om8.a(t91Var);
        if (t91Var.q()) {
            throw qm8.e("Expected 'null' literal");
        }
        return uu2.INSTANCE;
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
