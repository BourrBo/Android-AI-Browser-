package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y46 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ p82 m;
    public final /* synthetic */ ys4 n;
    public final /* synthetic */ ap4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y46(p82 p82Var, ys4 ys4Var, ap4 ap4Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = p82Var;
        this.n = ys4Var;
        this.o = ap4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new y46(this.m, this.n, this.o, g11Var, (byte) 0);
            case 1:
                return new y46(this.m, this.n, this.o, g11Var, (byte) 1);
            default:
                return new y46(this.m, this.n, this.o, g11Var, (byte) 2);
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
        return ((y46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ap4 ap4Var = this.o;
        ys4 ys4Var = this.n;
        p82 p82Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    c34 c34Var = new c34(ap4Var.c);
                    this.l = true;
                    return p82Var.f(ys4Var, c34Var, this) == e31Var ? e31Var : nm6Var;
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
                    c34 c34Var2 = new c34(ap4Var.c);
                    this.l = true;
                    return p82Var.f(ys4Var, c34Var2, this) == e31Var ? e31Var : nm6Var;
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
                    c34 c34Var3 = new c34(ap4Var.c);
                    this.l = true;
                    return p82Var.f(ys4Var, c34Var3, this) == e31Var ? e31Var : nm6Var;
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
