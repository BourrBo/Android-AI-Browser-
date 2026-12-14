package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iv implements AutoCloseable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ iv(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        switch (this.k) {
            case 0:
                kv kvVar = (kv) this.l;
                jv jvVar = (jv) this.m;
                synchronized (kvVar.a) {
                    kvVar.a.remove(jvVar);
                }
                return;
            case 1:
                ga0 ga0Var = (ga0) this.l;
                ga0Var.c.remove((z72) this.m);
                return;
            default:
                ga0 ga0Var2 = (ga0) this.l;
                ga0Var2.d.remove((m8) this.m);
                return;
        }
    }
}
