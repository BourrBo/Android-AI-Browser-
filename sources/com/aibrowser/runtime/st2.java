package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class st2 implements zz2 {
    public static final st2 a = new st2();
    public static final rt2 b = rt2.b;

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        pt2 pt2Var = (pt2) obj;
        pt2Var.getClass();
        om8.b(heVar);
        iu2 iu2Var = iu2.a;
        nn5 nn5VarD = iu2Var.d();
        nn5VarD.getClass();
        tw twVar = new tw(nn5VarD, (byte) 1);
        int size = pt2Var.size();
        he heVarK = heVar.k(twVar);
        Iterator<eu2> it = pt2Var.iterator();
        for (int i = 0; i < size; i++) {
            heVarK.P(twVar, i, iu2Var, it.next());
        }
        heVarK.V(twVar);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        om8.a(t91Var);
        return new pt2((List) new vw(iu2.a, (byte) 0).i(t91Var));
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return b;
    }
}
