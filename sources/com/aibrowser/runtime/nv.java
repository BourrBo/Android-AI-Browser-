package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nv extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nv(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new nv((byte) 0, g11Var, (tv) obj2);
            case 1:
                return new nv((byte) 1, g11Var, (o61) obj2);
            default:
                return new nv((byte) 2, g11Var, (pd6) obj2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ((nv) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31.k;
            case 1:
                return ((nv) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((nv) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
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
                tv tvVar = (tv) obj2;
                mz4 mz4Var = tvVar.b.e;
                mv mvVar = new mv(tvVar, (byte) 0);
                this.l = true;
                if (mz4Var.k.f0(mvVar, this) == e31Var) {
                    return e31Var;
                }
                lw.m();
                return null;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    return ((o61) obj2).e(this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                k15 k15Var = new k15();
                pd6 pd6Var = (pd6) obj2;
                lq5 lq5Var = pd6Var.y.a;
                bs1 bs1Var = new bs1(k15Var, pd6Var, (byte) 6);
                this.l = true;
                lq5Var.f0(bs1Var, this);
                return e31Var;
        }
    }
}
