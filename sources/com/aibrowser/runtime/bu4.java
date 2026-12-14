package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bu4 implements ku3, d31 {
    public final /* synthetic */ ku3 k;
    public final u21 l;

    public bu4(ku3 ku3Var, u21 u21Var) {
        this.k = ku3Var;
        this.l = u21Var;
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return this.k.getValue();
    }

    @Override // com.aibrowser.runtime.ku3
    public final void setValue(Object obj) {
        this.k.setValue(obj);
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        return this.l;
    }
}
