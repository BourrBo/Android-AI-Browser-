package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ gt3 m;
    public final /* synthetic */ at4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(at4 at4Var, gt3 gt3Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.n = at4Var;
        this.m = gt3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        at4 at4Var = this.n;
        gt3 gt3Var = this.m;
        switch (b) {
            case 0:
                return new a0(at4Var, gt3Var, g11Var);
            case 1:
                return new a0(gt3Var, at4Var, g11Var, (byte) 1);
            default:
                return new a0(gt3Var, at4Var, g11Var, (byte) 2);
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
            case 1:
                break;
        }
        return ((a0) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        at4 at4Var = this.n;
        gt3 gt3Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    bt4 bt4Var = new bt4(at4Var);
                    this.l = true;
                    return gt3Var.a(bt4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    return gt3Var.a(at4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    return gt3Var.a(at4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(gt3 gt3Var, at4 at4Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = gt3Var;
        this.n = at4Var;
    }
}
