package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wb extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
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
        }
        return ((wb) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Object obj = this.o;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new wb((ac) obj2, this.n, (q82) obj, g11Var, (byte) 0);
            case 1:
                return new wb((zi4) obj2, (tf6) this.n, (o82) obj, g11Var, (byte) 1);
            default:
                return new wb((wj5) obj2, this.n, (pg6) obj, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        float f;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        Object obj2 = this.m;
        Object obj3 = this.n;
        Object obj4 = this.o;
        switch (b) {
            case 0:
                ac acVar = (ac) obj2;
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
                acVar.h(obj3);
                sb sbVar = new sb(acVar, (byte) 3);
                y yVar = new y((q82) obj4, acVar, null, (byte) 5);
                this.l = true;
                return xl0.c(sbVar, yVar, this) == e31Var ? e31Var : nm6Var;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    Object objE = ((zi4) obj2).e((tf6) obj3, (o82) obj4, this);
                    return objE == e31Var ? e31Var : objE;
                }
                if (z2) {
                    et2.M(obj);
                    return obj;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                pg6 pg6Var = (pg6) obj4;
                wj5 wj5Var = (wj5) obj2;
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    wj5Var.x();
                    hi4 hi4Var = wj5Var.b;
                    wj5Var.m = Long.MIN_VALUE;
                    wj5Var.D(0.0f);
                    if (obj3.equals(wj5Var.c.getValue())) {
                        f = -4.0f;
                    } else {
                        f = obj3.equals(hi4Var.getValue()) ? -5.0f : -3.0f;
                    }
                    pg6Var.q(obj3);
                    pg6Var.n(0L);
                    hi4Var.setValue(obj3);
                    wj5Var.D(0.0f);
                    wj5Var.r(obj3);
                    pg6Var.j(f);
                    if (f == -3.0f) {
                        this.l = true;
                        if (wj5Var.G(this) == e31Var) {
                            return e31Var;
                        }
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                pg6Var.i();
                return nm6Var;
        }
    }
}
