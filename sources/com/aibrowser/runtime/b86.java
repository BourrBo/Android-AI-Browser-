package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b86 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ ra6 m;
    public final /* synthetic */ fp4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b86(fp4 fp4Var, ra6 ra6Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 3;
        this.n = fp4Var;
        this.m = ra6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        fp4 fp4Var = this.n;
        ra6 ra6Var = this.m;
        switch (b) {
            case 0:
                return new b86(ra6Var, fp4Var, g11Var, (byte) 0);
            case 1:
                return new b86(ra6Var, fp4Var, g11Var, (byte) 1);
            case 2:
                return new b86(ra6Var, fp4Var, g11Var, (byte) 2);
            case 3:
                return new b86(fp4Var, ra6Var, g11Var);
            default:
                return new b86(ra6Var, fp4Var, g11Var, (byte) 4);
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
            case 2:
                break;
            case 3:
                break;
        }
        return ((b86) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        fp4 fp4Var = this.n;
        ra6 ra6Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    return ra6Var.i(fp4Var, this) == e31Var ? e31Var : nm6Var;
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
                    return ra6Var.i(fp4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    return ra6Var.e(fp4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    t20 t20Var = new t20(ra6Var, (byte) 1);
                    this.l = true;
                    return f56.e(fp4Var, t20Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z4) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    this.l = true;
                    return ra6Var.i(fp4Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z5) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b86(ra6 ra6Var, fp4 fp4Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = ra6Var;
        this.n = fp4Var;
    }
}
