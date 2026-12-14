package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iu2 implements zz2 {
    public static final iu2 a = new iu2();
    public static final pn5 b = hq2.k("com.aibrowser.runtime.eu2", lp4.c, new nn5[0], new hn2(3));

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        eu2 eu2Var = (eu2) obj;
        eu2Var.getClass();
        om8.b(heVar);
        if (eu2Var instanceof ev2) {
            heVar.Q(hv2.a, eu2Var);
            return;
        }
        if (eu2Var instanceof yu2) {
            heVar.Q(bv2.a, eu2Var);
        } else if (eu2Var instanceof pt2) {
            heVar.Q(st2.a, eu2Var);
        } else {
            bv1.p();
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        return om8.a(t91Var).g();
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
