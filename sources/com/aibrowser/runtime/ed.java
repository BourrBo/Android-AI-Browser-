package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ed implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ z72 l;

    public /* synthetic */ ed(z72 z72Var, byte b) {
        this.k = b;
        this.l = z72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        z72 z72Var = this.l;
        switch (b) {
            case 0:
                z72Var.a();
                break;
            case 1:
                z72Var.a();
                break;
            case 2:
                z72Var.a();
                break;
            case 3:
                z72Var.a();
                break;
            default:
                z72Var.a();
                break;
        }
    }
}
