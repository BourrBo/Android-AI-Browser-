package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p5 implements ha2 {
    public final o62 k;
    public final o62 l;
    public volatile w41 m;
    public final Object n = new Object();

    public p5(o62 o62Var) {
        this.k = o62Var;
        this.l = o62Var;
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        o62 o62Var = this.k;
                        l5 l5Var = new l5(this.l, (byte) 0);
                        ms6 ms6VarF = o62Var.f();
                        o31 o31VarY = hq2.y(o62Var);
                        o31VarY.getClass();
                        u51 u51Var = new u51(ms6VarF, l5Var, o31VarY);
                        gy2 gy2VarB = f35.a.b(n5.class);
                        String strQ = gy2VarB.q();
                        if (strQ == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        this.m = ((n5) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ))).b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.m;
    }
}
