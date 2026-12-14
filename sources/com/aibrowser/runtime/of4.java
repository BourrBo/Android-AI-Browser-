package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class of4 extends x26 implements p82 {
    public byte k;
    public /* synthetic */ f12 l;
    public /* synthetic */ Object m;
    public final /* synthetic */ bg4 n;
    public final /* synthetic */ ng3 o;
    public bv3 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of4(g11 g11Var, bg4 bg4Var, ng3 ng3Var) {
        super(3, g11Var);
        this.n = bg4Var;
        this.o = ng3Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        of4 of4Var = new of4((g11) obj3, this.n, this.o);
        of4Var.l = (f12) obj;
        of4Var.m = obj2;
        return of4Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        f12 f12Var;
        int iIntValue;
        cg4 cg4Var;
        bv3 bv3Var;
        lq5 lq5Var;
        e12 oaVar;
        ng3 ng3Var = this.o;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bg4 bg4Var = this.n;
        e31 e31Var = e31.k;
        try {
            if (b != 0) {
                if (b == 1) {
                    iIntValue = this.q;
                    bv3Var = this.p;
                    cg4Var = (cg4) this.m;
                    f12Var = this.l;
                    et2.M(obj);
                } else {
                    if (b != 2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
            }
            et2.M(obj);
            f12Var = this.l;
            iIntValue = ((Number) this.m).intValue();
            cg4Var = bg4Var.i;
            bv3Var = cg4Var.a;
            this.l = f12Var;
            this.m = cg4Var;
            this.p = bv3Var;
            this.q = iIntValue;
            this.k = (byte) 1;
            if (bv3Var.a(this) != e31Var) {
            }
            oz5 oz5Var = cg4Var.b.k;
            if (oz5Var.u(ng3Var).equals(lg3.b)) {
                oaVar = new sj3(new ta2[0], (byte) 20);
                bv3Var.b(null);
            } else {
                if (!(oz5Var.u(ng3Var) instanceof jg3)) {
                    oz5Var.K(ng3Var, lg3.c);
                }
                bv3Var.b(null);
                o oVar = (o) bg4Var.f.l;
                int iOrdinal = ng3Var.ordinal();
                if (iOrdinal == 1) {
                    lq5Var = ((te2) oVar.l).b;
                } else if (iOrdinal == 2) {
                    lq5Var = ((te2) oVar.m).b;
                } else {
                    lw.n("invalid load type for hints");
                    lq5Var = null;
                }
                oaVar = new oa(t60.v(lq5Var, iIntValue == 0 ? 0 : 1), iIntValue, (byte) 10);
            }
            this.l = null;
            this.m = null;
            this.p = null;
            this.k = (byte) 2;
            if (f12Var instanceof kd6) {
                throw ((kd6) f12Var).k;
            }
            Object objF0 = oaVar.f0(f12Var, this);
            if (objF0 != e31Var) {
                objF0 = nm6Var;
            }
            return objF0 == e31Var ? e31Var : nm6Var;
        } catch (Throwable th) {
            bv3Var.b(null);
            throw th;
        }
    }
}
