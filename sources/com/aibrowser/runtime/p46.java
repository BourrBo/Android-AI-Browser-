package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p46 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ r46 m;
    public final /* synthetic */ wc0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p46(r46 r46Var, wc0 wc0Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = r46Var;
        this.n = wc0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        wc0 wc0Var = this.n;
        r46 r46Var = this.m;
        switch (b) {
            case 0:
                return new p46(r46Var, wc0Var, g11Var, (byte) 0);
            case 1:
                return new p46(r46Var, wc0Var, g11Var, (byte) 1);
            default:
                return new p46(r46Var, wc0Var, g11Var, (byte) 2);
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
        return ((p46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        wc0 wc0Var = this.n;
        r46 r46Var = this.m;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        byte b2 = 1;
        g11 g11Var = null;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    lc lcVar = (lc) r46Var.b.l;
                    String str = wc0Var.a;
                    this.l = true;
                    Object objR = y75.R(this, new k61(lcVar, str, null), (AiBrowserDatabase) lcVar.k);
                    if (objR != e31Var) {
                        objR = nm6Var;
                    }
                    if (objR == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    lc lcVar2 = (lc) r46Var.b.l;
                    String str2 = wc0Var.a;
                    this.l = true;
                    Object objR2 = y75.R(this, new i95(lcVar2, str2, g11Var, b2), (AiBrowserDatabase) lcVar2.k);
                    if (objR2 != e31Var) {
                        objR2 = nm6Var;
                    }
                    if (objR2 == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    lc lcVar3 = (lc) r46Var.b.l;
                    String str3 = wc0Var.a;
                    boolean z4 = !wc0Var.f;
                    this.l = true;
                    Object objR3 = y75.R(this, new m95(lcVar3, str3, z4, null), (AiBrowserDatabase) lcVar3.k);
                    if (objR3 != e31Var) {
                        objR3 = nm6Var;
                    }
                    if (objR3 == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
        }
    }
}
