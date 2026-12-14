package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yb extends x26 implements p82 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public /* synthetic */ Object m;
    public /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(eh0 eh0Var, j7 j7Var, g11 g11Var) {
        super(3, g11Var);
        this.m = eh0Var;
        this.n = j7Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return new yb((eh0) this.m, (j7) this.n, (g11) obj3).invokeSuspend(nm6Var);
            default:
                yb ybVar = new yb(3, (g11) obj3);
                ybVar.m = (ss3) obj;
                ybVar.n = (ss3) obj2;
                return ybVar.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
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
                zb zbVar = (zb) ((eh0) this.m).l;
                j7 j7Var = (j7) this.n;
                this.l = true;
                return j7Var.invoke(zbVar, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z2 = this.l;
                if (z2) {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ss3 ss3Var = (ss3) this.m;
                    et2.M(obj);
                    return ss3Var;
                }
                et2.M(obj);
                ss3 ss3Var2 = (ss3) this.m;
                ss3 ss3Var3 = (ss3) this.n;
                this.m = ss3Var3;
                this.l = true;
                ((vx5) ss3Var2.b.o).a(null);
                return nm6Var == e31Var ? e31Var : ss3Var3;
        }
    }

    public /* synthetic */ yb(int i, g11 g11Var) {
        super(i, g11Var);
    }
}
