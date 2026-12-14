package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nu0 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zu0 l;

    public /* synthetic */ nu0(zu0 zu0Var, byte b) {
        this.k = b;
        this.l = zu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        zu0 zu0Var = this.l;
        switch (b) {
            case 0:
                zu0.i(zu0Var);
                break;
            default:
                zu0Var.invalidateOptionsMenu();
                break;
        }
    }
}
