package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u06 extends ic1 implements ep4, y22, q32 {
    public z72 A;
    public boolean B;
    public final f36 C;

    public u06(z72 z72Var) {
        this.A = z72Var;
        lf lfVar = new lf(this, (byte) 2);
        to4 to4Var = z26.a;
        f36 f36Var = new f36(null, null, lfVar);
        e1(f36Var);
        this.C = f36Var;
    }

    @Override // com.aibrowser.runtime.y22
    public final void D(s32 s32Var) {
        this.B = s32Var.b();
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        this.C.J();
    }

    @Override // com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        this.C.q0(to4Var, uo4Var, j);
    }

    @Override // com.aibrowser.runtime.ep4
    public final long s() {
        return ds3.o.a(t60.Q(this).I);
    }
}
