package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class zt4 extends yt5 {
    public final lt3 n;
    public volatile fd6 o;
    public volatile fd6 p;

    public zt4(vq1 vq1Var, int i, String str) {
        super(vq1Var, ut0.a.incrementAndGet());
        lt3 lt3Var = pi3.a;
        this.n = new lt3();
        new du3();
    }

    public fd6 b(long j, long j2, String str) {
        fd6 fd6Var;
        synchronized (this.n) {
            try {
                lt3 lt3Var = this.n;
                Object objE = lt3Var.e(j);
                if (objE == null) {
                    fd6 fd6Var2 = new fd6(j, j2, str, this);
                    lt3Var.i(j, fd6Var2);
                    objE = fd6Var2;
                }
                fd6Var = (fd6) objE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fd6Var;
    }
}
