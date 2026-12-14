package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g20 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ hj5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g20(boolean z, hj5 hj5Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 1;
        this.l = z;
        this.m = hj5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new g20(this.m, g11Var, (byte) 0);
            case 1:
                return new g20(this.l, this.m, g11Var);
            default:
                return new g20(this.m, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((g20) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                ((g20) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            default:
                return ((g20) create((nm6) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        hj5 hj5Var = this.m;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    Object objG = ds3.G(rl3.y(hj5Var.e), new g20(hj5Var, (g11) null, (byte) 2), this);
                    if (objG != e31Var) {
                        objG = nm6Var;
                    }
                    if (objG == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 1:
                et2.M(obj);
                if (!this.l) {
                    hj5Var.b.K(-1);
                }
                return nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    if (he.x(1500L, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                hj5Var.b.K(-1);
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g20(hj5 hj5Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = hj5Var;
    }
}
