package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l41 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ k82 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l41(g11 g11Var, k82 k82Var) {
        super(2, g11Var);
        this.k = (byte) 2;
        this.n = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                l41 l41Var = new l41((byte) 0, g11Var, this.n);
                l41Var.m = obj;
                return l41Var;
            case 1:
                l41 l41Var2 = new l41((byte) 1, g11Var, this.n);
                l41Var2.m = obj;
                return l41Var2;
            default:
                l41 l41Var3 = new l41(g11Var, this.n);
                l41Var3.m = obj;
                return l41Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((l41) create((vi4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((l41) create((vi4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((l41) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        k82 k82Var = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                this.l = true;
                Object objA = k82Var.A(this);
                return objA == e31Var ? e31Var : objA;
            case 1:
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                this.l = true;
                Object objA2 = k82Var.A(this);
                return objA2 == e31Var ? e31Var : objA2;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    if (((d31) this.m).w().b0(rf6.l) != null) {
                        this.l = true;
                        Object objA3 = k82Var.A(this);
                        return objA3 == e31Var ? e31Var : objA3;
                    }
                    lw.r("Expected a TransactionElement in the CoroutineContext but none was found.");
                } else {
                    if (z3) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l41(byte b, g11 g11Var, k82 k82Var) {
        super(2, g11Var);
        this.k = b;
        this.n = k82Var;
    }
}
