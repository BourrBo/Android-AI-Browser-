package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gs0 extends h0 {
    public final zz2 a;

    public gs0(zz2 zz2Var) {
        this.a = zz2Var;
    }

    @Override // com.aibrowser.runtime.zz2
    public void a(he heVar, Object obj) {
        int iH = h(obj);
        nn5 nn5VarD = d();
        nn5VarD.getClass();
        he heVarK = heVar.k(nn5VarD);
        Iterator itG = g(obj);
        for (int i = 0; i < iH; i++) {
            heVarK.P(d(), i, this.a, itG.next());
        }
        heVarK.V(nn5VarD);
    }

    @Override // com.aibrowser.runtime.h0
    public void j(kx0 kx0Var, int i, Object obj) {
        m(i, obj, kx0Var.o(d(), i, this.a, null));
    }

    public void m(int i, Object obj, Object obj2) {
        ((dt4) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }
}
