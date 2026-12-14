package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cl extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl(Object obj, Object obj2, Object obj3, Object obj4, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        switch (b) {
            case 0:
                return new cl(this.m, (al) obj4, (ku3) obj3, (ku3) obj2, g11Var, (byte) 0);
            case 1:
                cl clVar = new cl((e12) obj4, (hu3) obj3, this.p, g11Var, (byte) 1);
                clVar.m = obj;
                return clVar;
            case 2:
                cl clVar2 = new cl((rd3) obj4, (cd3) obj3, (o82) obj2, g11Var, (byte) 2);
                clVar2.m = obj;
                return clVar2;
            default:
                return new cl((m15) this.m, (y05) obj4, (od3) obj3, (ex6) obj2, g11Var, (byte) 3);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((cl) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((cl) create((pq5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((cl) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((cl) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        e31 e31Var = e31.k;
        Object obj2 = this.n;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.o;
        Object obj4 = this.p;
        switch (b) {
            case 0:
                Object obj5 = this.m;
                al alVar = (al) obj2;
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    if (!qp2.o(obj5, alVar.e.getValue())) {
                        qx5 qx5Var = el.a;
                        nm nmVar = (nm) ((ku3) obj3).getValue();
                        this.l = true;
                        if (al.a(alVar, obj5, nmVar, this, 12) == e31Var) {
                            return e31Var;
                        }
                    }
                    return nm6Var;
                }
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                qx5 qx5Var2 = el.a;
                k82 k82Var = (k82) ((ku3) obj4).getValue();
                if (k82Var != null) {
                    k82Var.A(alVar.d());
                }
                return nm6Var;
            case 1:
                hu3 hu3Var = (hu3) obj3;
                pq5 pq5Var = (pq5) this.m;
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
                int iOrdinal = pq5Var.ordinal();
                if (iOrdinal == 0) {
                    this.m = null;
                    this.l = true;
                    if (((e12) obj2).f0(hu3Var, this) == e31Var) {
                        return e31Var;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        lw.q();
                        return null;
                    }
                    if (obj4 == y75.M) {
                        hu3Var.x();
                    } else {
                        hu3Var.B(obj4);
                    }
                }
                return nm6Var;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    d31 d31Var = (d31) this.m;
                    za1 za1Var = ui1.a;
                    od2 od2Var = mk3.a.p;
                    dl dlVar = new dl((rd3) obj2, (cd3) obj3, d31Var, (o82) obj4, null, (byte) 1);
                    this.l = true;
                    if (qp2.o0(od2Var, dlVar, this) == e31Var) {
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
            default:
                ex6 ex6Var = (ex6) obj4;
                od3 od3Var = (od3) obj3;
                y05 y05Var = (y05) obj2;
                boolean z4 = this.l;
                try {
                    if (!z4) {
                        et2.M(obj);
                        kr3 kr3Var = (kr3) ((m15) this.m).k;
                        if (kr3Var != null) {
                            kr3Var.l = qp2.j(y05Var.x);
                        }
                        this.l = true;
                        Object objO0 = qp2.o0(y05Var.a, new g21(y05Var, new x05(y05Var, null), ip2.q(getContext()), null), this);
                        if (objO0 != e31Var) {
                            objO0 = nm6Var;
                        }
                        if (objO0 != e31Var) {
                            objO0 = nm6Var;
                        }
                        if (objO0 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z4) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    od3Var.m().f(ex6Var);
                    return nm6Var;
                } catch (Throwable th) {
                    od3Var.m().f(ex6Var);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
        this.p = obj3;
    }
}
