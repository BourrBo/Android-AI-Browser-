package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class pd5 extends m0 implements f31 {
    public final g11 o;

    public pd5(g11 g11Var, u21 u21Var) {
        super(u21Var, true);
        this.o = g11Var;
    }

    @Override // com.aibrowser.runtime.kt2
    public final boolean U() {
        return true;
    }

    @Override // com.aibrowser.runtime.f31
    public final f31 getCallerFrame() {
        g11 g11Var = this.o;
        if (g11Var instanceof f31) {
            return (f31) g11Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.kt2
    public void n(Object obj) throws ni1 {
        he.g0(vp2.n(this.o), rl3.R(obj));
    }

    @Override // com.aibrowser.runtime.kt2
    public void o(Object obj) {
        this.o.resumeWith(rl3.R(obj));
    }

    public void m0() {
    }
}
