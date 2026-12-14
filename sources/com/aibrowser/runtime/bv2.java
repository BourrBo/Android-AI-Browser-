package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bv2 implements zz2 {
    public static final bv2 a = new bv2();
    public static final av2 b = av2.b;

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        yu2 yu2Var = (yu2) obj;
        yu2Var.getClass();
        om8.b(heVar);
        new ae2(e06.a, iu2.a, (byte) 1).a(heVar, yu2Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        om8.a(t91Var);
        return new yu2((Map) new ae2(e06.a, iu2.a, (byte) 1).b(t91Var));
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
