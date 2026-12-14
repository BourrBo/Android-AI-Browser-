package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ns extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns(byte b, g11 g11Var, Object obj) {
        super(1, g11Var);
        this.k = b;
        this.m = obj;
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
            case 2:
                break;
        }
        return ((ns) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                return new ns((byte) 0, g11Var, (qs) obj);
            case 1:
                return new ns((byte) 1, g11Var, (k61) obj);
            case 2:
                return new ns((byte) 2, g11Var, (rl5) obj);
            default:
                return new ns((byte) 3, g11Var, (ff6) obj);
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
                qs qsVar = (qs) obj2;
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    if (!qsVar.x) {
                        lr1 lr1Var = qsVar.b;
                        this.l = true;
                        if (lr1Var.e(this) == e31Var) {
                            return e31Var;
                        }
                    }
                    qsVar.k();
                    qsVar.q(new Long(qsVar.d()));
                    return nr.k;
                }
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                qsVar.x = true;
                qsVar.k();
                qsVar.q(new Long(qsVar.d()));
                return nr.k;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    Object objA = ((k61) obj2).A(this);
                    return objA == e31Var ? e31Var : objA;
                }
                if (z2) {
                    et2.M(obj);
                    return obj;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                rl5 rl5Var = (rl5) obj2;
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
                gh4 gh4VarH = rl5Var.h();
                if (gh4VarH == null) {
                    return nm6Var;
                }
                an anVar = (an) gh4VarH.k;
                long j = ((zb6) gh4VarH.l).a;
                fo4 fo4Var = rl5Var.E;
                if (fo4Var == null) {
                    return nm6Var;
                }
                this.l = true;
                Object objD = fo4Var.d(anVar, j, this);
                if (objD != e31Var) {
                    objD = nm6Var;
                }
                return objD == e31Var ? e31Var : nm6Var;
            default:
                boolean z4 = this.l;
                if (z4) {
                    if (z4) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                ff6 ff6Var = (ff6) obj2;
                this.l = true;
                jl0 jl0Var = new jl0(1, vp2.n(this));
                jl0Var.t();
                ff6Var.b.c.setValue(Boolean.TRUE);
                ff6Var.c = jl0Var;
                return jl0Var.p() == e31Var ? e31Var : nm6Var;
        }
    }
}
