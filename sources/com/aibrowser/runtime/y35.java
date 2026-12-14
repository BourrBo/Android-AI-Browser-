package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y35 extends n0 implements x21 {
    public final /* synthetic */ rx0 l;
    public final /* synthetic */ z35 m;

    /* JADX WARN: Illegal instructions before constructor call */
    public y35(rx0 rx0Var, z35 z35Var) {
        es3 es3Var = es3.m;
        this.l = rx0Var;
        this.m = z35Var;
        super(es3Var);
    }

    @Override // com.aibrowser.runtime.x21
    public final void d(u21 u21Var, Throwable th) throws Throwable {
        rx0 rx0Var = this.l;
        z35 z35Var = this.m;
        jd8.b(th, new f8(rx0Var, z35Var, (byte) 20));
        x21 x21Var = (x21) z35Var.k.b0(es3.m);
        if (x21Var == null) {
            throw th;
        }
        x21Var.d(u21Var, th);
    }
}
