package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pv extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ tv m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(tv tvVar, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = tvVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        tv tvVar = this.m;
        switch (b) {
            case 0:
                return new pv(tvVar, g11Var, (byte) 0);
            case 1:
                return new pv(tvVar, g11Var, (byte) 1);
            case 2:
                return new pv(tvVar, g11Var, (byte) 2);
            case 3:
                return new pv(tvVar, g11Var, (byte) 3);
            case 4:
                return new pv(tvVar, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new pv(tvVar, g11Var, (byte) 5);
            default:
                return new pv(tvVar, g11Var, (byte) 6);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                return e31Var;
            case 1:
                ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                return e31Var;
            case 2:
                return ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 3:
                return ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 4:
                return ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            default:
                return ((pv) create(d31Var, g11Var)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        tv tvVar = this.m;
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
                mz4 mz4Var = (mz4) tvVar.c.m;
                ov ovVar = new ov(tvVar, (byte) 0);
                this.l = true;
                if (mz4Var.k.f0(ovVar, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
            case 1:
                boolean z2 = this.l;
                if (z2) {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                mz4 mz4Var2 = (mz4) tvVar.c.n;
                ov ovVar2 = new ov(tvVar, (byte) 1);
                this.l = true;
                if (mz4Var2.k.f0(ovVar2, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    oz5 oz5Var = tvVar.c;
                    this.l = true;
                    Object objT = ((qs) oz5Var.l).t(this);
                    if (objT != e31Var) {
                        objT = nm6Var;
                    }
                    if (objT == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                tvVar.g();
                return nm6Var;
            case 3:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    oz5 oz5Var2 = tvVar.c;
                    this.l = true;
                    Object objC = ((qs) oz5Var2.l).c(this);
                    if (objC != e31Var) {
                        objC = nm6Var;
                    }
                    if (objC == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z4) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                tvVar.q = jr.k;
                tvVar.g();
                return nm6Var;
            case 4:
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    oz5 oz5Var3 = tvVar.c;
                    this.l = true;
                    Object objI = ((qs) oz5Var3.l).i(this);
                    if (objI != e31Var) {
                        objI = nm6Var;
                    }
                    if (objI == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z5) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                tvVar.g();
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.l;
                if (!z6) {
                    et2.M(obj);
                    oz5 oz5Var4 = tvVar.c;
                    this.l = true;
                    Object objO = ((qs) oz5Var4.l).o(this);
                    if (objO != e31Var) {
                        objO = nm6Var;
                    }
                    if (objO == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z6) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                tvVar.g();
                return nm6Var;
            default:
                boolean z7 = this.l;
                if (!z7) {
                    et2.M(obj);
                    oz5 oz5Var5 = tvVar.c;
                    this.l = true;
                    Object objS = ((qs) oz5Var5.l).s(this);
                    if (objS != e31Var) {
                        objS = nm6Var;
                    }
                    if (objS == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z7) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                tvVar.o = false;
                tvVar.p = null;
                tvVar.g();
                return nm6Var;
        }
    }
}
