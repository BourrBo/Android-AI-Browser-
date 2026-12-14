package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j73 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;

    public /* synthetic */ j73(k82 k82Var, byte b) {
        this.k = b;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                return (bd2) k82Var.A((y73) obj);
            default:
                k82 k82Var2 = (k82) obj;
                k82Var2.getClass();
                ((z72) obj2).getClass();
                return (AutoCloseable) k82Var.A(k82Var2);
        }
    }
}
