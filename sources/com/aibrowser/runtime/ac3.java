package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ac3 extends vx5 {
    public final g11 o;

    public ac3(u21 u21Var, o82 o82Var) {
        super(u21Var, false);
        this.o = vp2.g(this, this, o82Var);
    }

    @Override // com.aibrowser.runtime.kt2
    public final void d0() throws Throwable {
        try {
            he.g0(vp2.n(this.o), nm6.a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof ni1) {
                th = ((ni1) th).k;
            }
            resumeWith(new a65(th));
            throw th;
        }
    }
}
