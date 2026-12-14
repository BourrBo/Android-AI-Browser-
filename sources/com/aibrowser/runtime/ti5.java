package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ti5 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ bj5 m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ti5(bj5 bj5Var, String str, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = bj5Var;
        this.n = str;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        String str = this.n;
        bj5 bj5Var = this.m;
        switch (b) {
            case 0:
                return new ti5(bj5Var, str, g11Var, (byte) 0);
            case 1:
                return new ti5(bj5Var, str, g11Var, (byte) 1);
            case 2:
                return new ti5(bj5Var, str, g11Var, (byte) 2);
            default:
                return new ti5(bj5Var, str, g11Var, (byte) 3);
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
        }
        return ((ti5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        String str = this.n;
        bj5 bj5Var = this.m;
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
                d14 d14Var = bj5Var.d;
                this.l = true;
                Object objC = le8.c(this, new h30(str, (byte) 16), ((cj5) d14Var.l).a, false, true);
                if (objC != e31Var) {
                    objC = nm6Var;
                }
                if (objC != e31Var) {
                    objC = nm6Var;
                }
                return objC == e31Var ? e31Var : nm6Var;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    return bj5Var.h(str, this) == e31Var ? e31Var : nm6Var;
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
                    gm2 gm2Var = bj5Var.c;
                    this.l = true;
                    return gm2Var.J(str, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    gm2 gm2Var2 = bj5Var.c;
                    this.l = true;
                    return gm2Var2.J(str, this) == e31Var ? e31Var : nm6Var;
                }
                if (z4) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
