package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vq1 implements AutoCloseable {
    public static final vq1 m;
    public static zt4 n;
    public static final uq1 o;
    public final Object k;
    public volatile boolean l;

    static {
        vq1 vq1Var = new vq1();
        m = vq1Var;
        pq1 pq1Var = new pq1(vq1Var);
        n = pq1Var;
        o = new uq1(-1L, -1L, "Empty Thread", pq1Var);
        ut0.a.incrementAndGet();
    }

    public vq1() {
        wq1 wq1Var = wq1.k;
        this.k = new Object();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        wq1.k.close();
    }
}
