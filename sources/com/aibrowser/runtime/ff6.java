package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ff6 {
    public final wu3 a;
    public final lu3 b = new lu3(Boolean.FALSE);
    public jl0 c;

    public ff6(wu3 wu3Var) {
        this.a = wu3Var;
    }

    public final void a() {
        this.b.c.setValue(Boolean.FALSE);
    }

    public final boolean b() {
        lu3 lu3Var = this.b;
        return ((Boolean) lu3Var.b.getValue()).booleanValue() || ((Boolean) lu3Var.c.getValue()).booleanValue();
    }

    public final Object c(qu3 qu3Var, x26 x26Var) {
        s75 s75Var = new s75(this, new ns((byte) 3, null, this), qu3Var, null, (byte) 3);
        wu3 wu3Var = this.a;
        wu3Var.getClass();
        Object objE = qp2.E(new yo2(qu3Var, wu3Var, s75Var, null, (byte) 1), x26Var);
        return objE == e31.k ? objE : nm6.a;
    }
}
