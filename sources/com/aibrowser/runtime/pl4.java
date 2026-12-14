package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/pl4;", "Lcom/aibrowser/runtime/gs6;", "pdf"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class pl4 extends gs6 {
    public final yk4 b;
    public final tk4 c;
    public final p9 d;
    public final xy5 e;
    public final nl4 f;
    public wk4 g;
    public String h;
    public vx5 i;
    public String j;
    public boolean k;
    public final mz4 l;

    public pl4(yk4 yk4Var, tk4 tk4Var, p9 p9Var) {
        yk4Var.getClass();
        p9Var.getClass();
        this.b = yk4Var;
        this.c = tk4Var;
        this.d = p9Var;
        xy5 xy5VarM = rl3.m(new ml4(1023, null));
        this.e = xy5VarM;
        this.f = new nl4(32768);
        this.l = qp2.q(xy5VarM);
    }

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        wk4 wk4Var = this.g;
        if (wk4Var != null) {
            wk4Var.close();
        }
        this.g = null;
        this.f.evictAll();
    }
}
