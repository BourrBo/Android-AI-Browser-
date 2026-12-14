package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ou0 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ ou0(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                zu0 zu0Var = (zu0) obj2;
                zu0Var.k.a(new qu0((f44) obj, zu0Var));
                break;
            default:
                ((jl0) obj2).C((od2) obj);
                break;
        }
    }
}
