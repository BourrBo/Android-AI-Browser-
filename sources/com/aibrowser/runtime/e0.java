package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zq0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(zq0 zq0Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = zq0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        zq0 zq0Var = this.l;
        switch (b) {
            case 0:
                return new e0(zq0Var, g11Var, (byte) 0);
            default:
                return new e0(zq0Var, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                ((e0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((e0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        zq0 zq0Var = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                if (zq0Var.N == null) {
                    rg2 rg2Var = new rg2();
                    gt3 gt3Var = zq0Var.A;
                    if (gt3Var != null) {
                        qp2.U(zq0Var.S0(), null, null, new w(gt3Var, rg2Var, null, (byte) 0), 3);
                    }
                    zq0Var.N = rg2Var;
                }
                break;
            default:
                et2.M(obj);
                rg2 rg2Var2 = zq0Var.N;
                if (rg2Var2 != null) {
                    sg2 sg2Var = new sg2(rg2Var2);
                    gt3 gt3Var2 = zq0Var.A;
                    if (gt3Var2 != null) {
                        qp2.U(zq0Var.S0(), null, null, new w(gt3Var2, sg2Var, null, (byte) 1), 3);
                    }
                    zq0Var.N = null;
                }
                break;
        }
        return nm6Var;
    }
}
