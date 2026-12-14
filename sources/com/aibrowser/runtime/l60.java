package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class l60 extends ic1 implements km5 {
    public h60 A;
    public float B;
    public lw5 C;
    public bq5 D;
    public final wi0 E;

    public l60(float f, lw5 lw5Var, bq5 bq5Var) {
        this.B = f;
        this.C = lw5Var;
        this.D = bq5Var;
        wi0 wi0Var = new wi0(new xi0(), new b6(this, (byte) 4));
        e1(wi0Var);
        this.E = wi0Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        sm5.o(um5Var, this.D);
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean k() {
        return false;
    }
}
