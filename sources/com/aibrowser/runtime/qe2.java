package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qe2 implements ks6 {
    public static final lr0 d = new lr0((byte) 14);
    public final d73 a;
    public final ks6 b;
    public final l5 c;

    public qe2(d73 d73Var, ks6 ks6Var, gm2 gm2Var) {
        this.a = d73Var;
        this.b = ks6Var;
        this.c = new l5(gm2Var, (byte) 1);
    }

    @Override // com.aibrowser.runtime.ks6
    public final gs6 a(Class cls) {
        if (!this.a.containsKey(cls)) {
            return this.b.a(cls);
        }
        lw.w("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        return null;
    }

    @Override // com.aibrowser.runtime.ks6
    public final gs6 c(Class cls, bt3 bt3Var) {
        return this.a.containsKey(cls) ? this.c.c(cls, bt3Var) : this.b.c(cls, bt3Var);
    }
}
