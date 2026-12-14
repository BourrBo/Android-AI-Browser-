package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n46 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ r46 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n46(r46 r46Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = r46Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        r46 r46Var = this.m;
        switch (b) {
            case 0:
                return new n46(r46Var, g11Var, (byte) 0);
            default:
                return new n46(r46Var, g11Var, (byte) 1);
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
                ((n46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                return e31.k;
            default:
                return ((n46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        r46 r46Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                mz4 mz4Var = r46Var.i;
                lg lgVar = new lg(r46Var, (byte) 13);
                this.l = true;
                if (mz4Var.k.f0(lgVar, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    lc lcVar = (lc) r46Var.b.l;
                    this.l = true;
                    if (y75.R(this, new s75(lcVar, null), (AiBrowserDatabase) lcVar.k) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6.a;
        }
    }
}
