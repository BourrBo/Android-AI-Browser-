package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hv2 implements zz2 {
    public static final hv2 a = new hv2();
    public static final pn5 b = hq2.l("com.aibrowser.runtime.ev2", ht4.b, new nn5[0]);

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        ev2 ev2Var = (ev2) obj;
        ev2Var.getClass();
        om8.b(heVar);
        if (ev2Var instanceof uu2) {
            heVar.Q(wu2.a, uu2.INSTANCE);
        } else {
            heVar.Q(su2.a, (ru2) ev2Var);
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        au2 au2VarA = om8.a(t91Var);
        eu2 eu2VarG = au2VarA.g();
        if (eu2VarG instanceof ev2) {
            return (ev2) eu2VarG;
        }
        throw new cu2(qm8.f(-1, gt2.i(f35.a, eu2VarG.getClass(), new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ")), null, null, au2VarA.w().a.h ? qm8.i(-1, eu2VarG.toString()).toString() : null));
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
