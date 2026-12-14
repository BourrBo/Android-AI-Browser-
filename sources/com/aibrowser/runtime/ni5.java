package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ni5 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ bj5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ni5(bj5 bj5Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = bj5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        bj5 bj5Var = this.m;
        switch (b) {
            case 0:
                return new ni5(bj5Var, g11Var, (byte) 0);
            case 1:
                return new ni5(bj5Var, g11Var, (byte) 1);
            case 2:
                return new ni5(bj5Var, g11Var, (byte) 2);
            case 3:
                return new ni5(bj5Var, g11Var, (byte) 3);
            default:
                return new ni5(bj5Var, g11Var, (byte) 4);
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
                return ((ni5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 1:
                return ((ni5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 2:
                ((ni5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                return e31.k;
            case 3:
                return ((ni5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            default:
                return ((ni5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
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
                e12 e12VarT = t60.t(new kr(bj5Var.w, bj5Var.x, new mi5(3, null, (byte) 0), (byte) 8));
                r12 r12Var = new r12((byte) 14, null, bj5Var);
                this.l = true;
                return ds3.G(e12VarT, r12Var, this) == e31Var ? e31Var : nm6Var;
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
                xy5 xy5Var = bj5Var.k;
                mz4 mz4Var = bj5Var.w;
                mz4 mz4Var2 = bj5Var.x;
                mz4 mz4Var3 = bj5Var.s;
                oi5 oi5Var = new oi5(5, null);
                e12[] e12VarArr = {xy5Var, mz4Var, mz4Var2, mz4Var3};
                pi5 pi5Var = new pi5(bj5Var, (byte) 0);
                this.l = true;
                Object objQ = he.q(this, pi5Var, new t22((byte) 1, null, oi5Var), e12VarArr);
                if (objQ != e31Var) {
                    objQ = nm6Var;
                }
                return objQ == e31Var ? e31Var : nm6Var;
            case 2:
                boolean z3 = this.l;
                if (z3) {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                mz4 mz4Var4 = bj5Var.s;
                pi5 pi5Var2 = new pi5(bj5Var, (byte) 1);
                this.l = true;
                if (mz4Var4.k.f0(pi5Var2, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
            case 3:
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
                gm2 gm2Var = bj5Var.c;
                this.l = true;
                Object objB = ke8.b(this, new uc5((byte) 10), ((wg5) gm2Var.k).a, false, true);
                if (objB != e31Var) {
                    objB = nm6Var;
                }
                if (objB != e31Var) {
                    objB = nm6Var;
                }
                return objB == e31Var ? e31Var : nm6Var;
            default:
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    g71 g71Var = bj5Var.b;
                    this.l = true;
                    return g71Var.c(kg5.o, this) == e31Var ? e31Var : nm6Var;
                }
                if (z5) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
