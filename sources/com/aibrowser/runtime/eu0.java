package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eu0 implements fk0 {
    public final /* synthetic */ byte k;
    public final gu0 l;

    public /* synthetic */ eu0(gu0 gu0Var, byte b) {
        this.k = b;
        this.l = gu0Var;
    }

    @Override // com.aibrowser.runtime.fk0
    public final void g(tj0 tj0Var, Throwable th) {
        byte b = this.k;
        gu0 gu0Var = this.l;
        switch (b) {
            case 0:
                gu0Var.completeExceptionally(th);
                break;
            default:
                gu0Var.completeExceptionally(th);
                break;
        }
    }

    @Override // com.aibrowser.runtime.fk0
    public final void l(tj0 tj0Var, s55 s55Var) {
        byte b = this.k;
        gu0 gu0Var = this.l;
        switch (b) {
            case 0:
                if (!s55Var.a.A) {
                    gu0Var.completeExceptionally(new lu0(s55Var));
                } else {
                    gu0Var.complete(s55Var.b);
                }
                break;
            default:
                gu0Var.complete(s55Var);
                break;
        }
    }
}
