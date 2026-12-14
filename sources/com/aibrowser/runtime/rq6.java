package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rq6 extends kq3 implements ym1 {
    public gw1 A;
    public nq5 B;
    public ig6 y;
    public pt1 z;

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        k63Var.b();
        ig6 ig6Var = this.y;
        qq6 qq6Var = new qq6(this, (byte) 0);
        nq5 nq5Var = this.B;
        hg6 hg6VarA = ig6Var.a(qq6Var, nq5Var.l() ? new ps0(nq5Var.e) : null, null, new qq6(this, (byte) 1));
        nq5 nq5Var2 = this.B;
        long j = ((ps0) hg6VarA.getValue()).a;
        yt0 yt0Var = nq5Var2.c;
        if (nq5Var2.m() && ((Boolean) ((hi4) yt0Var.h).getValue()).booleanValue()) {
            j = ((ps0) ((hi4) yt0Var.i).getValue()).a;
        }
        long j2 = j;
        if (nq5Var2.m()) {
            nq5Var2.e = j2;
        }
        if (ps0.c(j2) == 0.0f) {
            return;
        }
        qg6 qg6Var = this.z.a;
        qg6 qg6Var2 = this.A.a;
        zm1.j(k63Var, j2, 0L, 0L, 0.0f, 126);
    }
}
