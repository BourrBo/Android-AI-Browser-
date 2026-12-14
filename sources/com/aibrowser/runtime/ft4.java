package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ft4 extends gs0 {
    public final et4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft4(zz2 zz2Var) {
        super(zz2Var);
        zz2Var.getClass();
        this.b = new et4(zz2Var.d());
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        int iH = h(obj);
        et4 et4Var = this.b;
        he heVarK = heVar.k(et4Var);
        o(heVarK, obj, iH);
        heVarK.V(et4Var);
    }

    @Override // com.aibrowser.runtime.h0, com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        return i(t91Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object e() {
        return (dt4) k(n());
    }

    @Override // com.aibrowser.runtime.h0
    public final Iterator g(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    public Object n() {
        return new boolean[0];
    }

    public void o(he heVar, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        heVar.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.A(this.b, i2, zArr[i2]);
        }
    }
}
