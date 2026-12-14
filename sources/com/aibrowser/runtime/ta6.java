package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ta6 extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ ra6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ta6(ra6 ra6Var, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.m = ra6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ta6) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        ra6 ra6Var = this.m;
        switch (b) {
            case 0:
                return new ta6(ra6Var, g11Var, (byte) 0);
            case 1:
                return new ta6(ra6Var, g11Var, (byte) 1);
            default:
                return new ta6(ra6Var, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ra6 ra6Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    ra6Var.d(this);
                    return nm6Var == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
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
                boolean zBooleanValue = ((Boolean) ra6Var.u.getValue()).booleanValue();
                this.l = true;
                ra6Var.c(zBooleanValue, this);
                return nm6Var == e31Var ? e31Var : nm6Var;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    return ra6Var.u(false, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
