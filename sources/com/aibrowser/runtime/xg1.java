package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xg1 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xg1(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.n = obj;
        this.l = i;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Object obj = this.m;
        byte b2 = this.l;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                ((yg1) obj2).c.f(b2, obj);
                break;
            default:
                ((d45) obj2).f(b2, obj);
                break;
        }
    }
}
