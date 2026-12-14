package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e04 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e04(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                e04 e04Var = new e04(2, g11Var, (byte) 0);
                e04Var.m = obj;
                return e04Var;
            default:
                e04 e04Var2 = new e04(2, g11Var, (byte) 1);
                e04Var2.m = obj;
                return e04Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((e04) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((e04) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        d31 d31Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    d31Var = (d31) this.m;
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d31Var = (d31) this.m;
                    et2.M(obj);
                }
                while (et2.F(d31Var.w())) {
                    ov3 ov3Var = new ov3((byte) 9);
                    this.m = d31Var;
                    this.l = true;
                    if (ip2.q(getContext()).c(this, ov3Var) == e31Var) {
                        return e31Var;
                    }
                }
                return nm6Var;
            default:
                f12 f12Var = (f12) this.m;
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
                lg4 lg4Var = new lg4(new j3(new df4(lq1.k)), lg4.e, lg4.f, new si2((byte) 27));
                this.m = null;
                this.l = true;
                return f12Var.d(lg4Var, this) == e31Var ? e31Var : nm6Var;
        }
    }
}
