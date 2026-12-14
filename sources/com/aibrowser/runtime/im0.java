package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class im0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ gt3 m;
    public final /* synthetic */ cw5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im0(gt3 gt3Var, cw5 cw5Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = gt3Var;
        this.n = cw5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        cw5 cw5Var = this.n;
        gt3 gt3Var = this.m;
        switch (b) {
            case 0:
                return new im0(gt3Var, cw5Var, g11Var, (byte) 0);
            default:
                return new im0(gt3Var, cw5Var, g11Var, (byte) 1);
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
                break;
        }
        return ((im0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        cw5 cw5Var = this.n;
        gt3 gt3Var = this.m;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                lq5 lq5Var = gt3Var.a;
                hm0 hm0Var = new hm0(cw5Var, (byte) 0);
                this.l = true;
                lq5Var.f0(hm0Var, this);
                return e31Var;
            default:
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                lq5 lq5Var2 = gt3Var.a;
                hm0 hm0Var2 = new hm0(cw5Var, (byte) 1);
                this.l = true;
                lq5Var2.f0(hm0Var2, this);
                return e31Var;
        }
    }
}
