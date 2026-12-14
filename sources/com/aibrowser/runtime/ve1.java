package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ve1 extends le1 implements o82 {
    public final we1 u;

    public ve1(we1 we1Var) {
        this.u = we1Var;
    }

    @Override // com.aibrowser.runtime.sz2
    public final yz2 S() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.je1
    public final xe1 Y() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ve1) this.u.A.getValue()).T(obj, obj2);
    }
}
