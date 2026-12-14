package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q46 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ r46 m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q46(r46 r46Var, String str, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = r46Var;
        this.n = str;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        String str = this.n;
        r46 r46Var = this.m;
        switch (b) {
            case 0:
                return new q46(r46Var, str, g11Var, (byte) 0);
            case 1:
                return new q46(r46Var, str, g11Var, (byte) 1);
            default:
                return new q46(r46Var, str, g11Var, (byte) 2);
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
        return ((q46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        String str = this.n;
        r46 r46Var = this.m;
        e31 e31Var = e31.k;
        g11 g11Var = null;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    lc lcVar = (lc) r46Var.b.l;
                    this.l = true;
                    return y75.R(this, new ub(lcVar, str, null, (byte) 6), (AiBrowserDatabase) lcVar.k) == e31Var ? e31Var : nm6Var;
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
                lc lcVar2 = (lc) r46Var.b.l;
                this.l = true;
                Object objR = y75.R(this, new i95(lcVar2, str, g11Var, (byte) 0), (AiBrowserDatabase) lcVar2.k);
                if (objR != e31Var) {
                    objR = nm6Var;
                }
                return objR == e31Var ? e31Var : nm6Var;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    gm2 gm2Var = (gm2) r46Var.b.o;
                    this.l = true;
                    return gm2Var.J(str, this) == e31Var ? e31Var : nm6Var;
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
