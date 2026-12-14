package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vd2 implements vo1 {
    public final /* synthetic */ vo1[] a;

    public vd2(vo1[] vo1VarArr) {
        this.a = vo1VarArr;
    }

    @Override // com.aibrowser.runtime.vo1
    public final void a(wo1 wo1Var) {
        for (vo1 vo1Var : this.a) {
            vo1Var.a(wo1Var);
        }
    }
}
