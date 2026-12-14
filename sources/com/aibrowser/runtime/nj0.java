package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nj0 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ f12 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj0(byte b, g11 g11Var, Object obj) {
        super(3, g11Var);
        this.k = b;
        this.o = obj;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.o;
        f12 f12Var = (f12) obj;
        g11 g11Var = (g11) obj3;
        switch (b) {
            case 0:
                nj0 nj0Var = new nj0((byte) 0, g11Var, (nr0) obj4);
                nj0Var.m = f12Var;
                nj0Var.n = obj2;
                return nj0Var.invokeSuspend(nm6Var);
            case 1:
                nj0 nj0Var2 = new nj0((byte) 1, g11Var, (mf4) obj4);
                nj0Var2.m = f12Var;
                nj0Var2.n = obj2;
                return nj0Var2.invokeSuspend(nm6Var);
            default:
                nj0 nj0Var3 = new nj0((byte) 2, g11Var, (bj5) obj4);
                nj0Var3.m = f12Var;
                nj0Var3.n = obj2;
                return nj0Var3.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        e12 x12Var;
        byte b = this.k;
        int i = 2;
        Object obj2 = this.o;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        byte b2 = 1;
        g11 g11Var = null;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    f12 f12Var = this.m;
                    ss3 ss3Var = new ss3((nr0) obj2, (lg4) this.n);
                    this.l = true;
                    if (f12Var.d(ss3Var, this) == e31Var) {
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
                mf4 mf4Var = (mf4) obj2;
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    f12 f12Var2 = this.m;
                    ff4 ff4Var = (ff4) this.n;
                    lg4 lg4Var = new lg4(new ba1(ff4Var.a.k, new hj0(2, null, (byte) 5), (byte) 14), new d14(mf4Var, mf4Var.d), new fr2(ff4Var.a, (byte) 12), ke0.u);
                    this.l = true;
                    if (f12Var2.d(lg4Var, this) == e31Var) {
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
                f12 f12Var3 = this.m;
                Object obj3 = this.n;
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    lv3 lv3Var = (lv3) obj3;
                    if (lv3Var == null) {
                        x12Var = new j3(new lg4(new j3(new df4(lq1.k)), lg4.e, lg4.f, new si2((byte) 27)));
                    } else {
                        x12Var = new x12(new e04(i, g11Var, b2), new mf4(new jg4((byte) 0, null, new h2((byte) 23, (bj5) obj2, lv3Var, false)), new kg4(20, 5, 60)).e);
                    }
                    this.m = null;
                    this.n = null;
                    this.l = true;
                    if (f12Var3 instanceof kd6) {
                        throw ((kd6) f12Var3).k;
                    }
                    Object objF0 = x12Var.f0(f12Var3, this);
                    if (objF0 != e31Var) {
                        objF0 = nm6Var;
                    }
                    if (objF0 == e31Var) {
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
