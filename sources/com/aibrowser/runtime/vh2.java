package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vh2 extends xh2 {
    public final /* synthetic */ byte d;
    public final vj0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh2(c55 c55Var, sj0 sj0Var, m11 m11Var, vj0 vj0Var, byte b) {
        super(c55Var, sj0Var, m11Var);
        this.d = b;
        this.e = vj0Var;
    }

    @Override // com.aibrowser.runtime.xh2
    public final Object a(p34 p34Var, Object[] objArr) {
        byte b = this.d;
        vj0 vj0Var = this.e;
        switch (b) {
            case 0:
                return vj0Var.j(p34Var);
            default:
                tj0 tj0Var = (tj0) vj0Var.j(p34Var);
                g11 g11Var = (g11) objArr[objArr.length - 1];
                try {
                    jl0 jl0Var = new jl0(1, vp2.n(g11Var));
                    jl0Var.t();
                    jl0Var.v(new g33(tj0Var, (byte) 2));
                    tj0Var.j(new h33(jl0Var, (byte) 1));
                    return jl0Var.p();
                } catch (Exception e) {
                    to8.c(e, g11Var);
                    return e31.k;
                }
        }
    }
}
