package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c86 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ ra6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c86(ra6 ra6Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = ra6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        ra6 ra6Var = this.m;
        switch (b) {
            case 0:
                return new c86(ra6Var, g11Var, (byte) 0);
            case 1:
                return new c86(ra6Var, g11Var, (byte) 1);
            default:
                return new c86(ra6Var, g11Var, (byte) 2);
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
        return ((c86) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        ra6 ra6Var = this.m;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    if (ra6Var.A(this) == e31Var) {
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
                    this.l = true;
                    ra6Var.getClass();
                    d45 d45VarB = fo2.B(new m20(ra6Var, (byte) 5));
                    la6 la6Var = la6.r;
                    t4 t4Var = t60.w;
                    pj6.S(2, la6Var);
                    Object objF0 = t60.v(t60.u(d45VarB, t4Var, la6Var), 1).f0(new ma6(ra6Var, (byte) 0), this);
                    if (objF0 != e31Var) {
                        objF0 = nm6Var;
                    }
                    if (objF0 == e31Var) {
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
                    this.l = true;
                    ra6Var.getClass();
                    Object objF1 = t60.u(fo2.B(new m20(ra6Var, (byte) 4)), new xn5((byte) 23), t60.x).f0(new ma6(ra6Var, (byte) 1), this);
                    if (objF1 != e31Var) {
                        objF1 = nm6Var;
                    }
                    if (objF1 == e31Var) {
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
