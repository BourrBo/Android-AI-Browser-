package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rw0 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public boolean l;
    public /* synthetic */ float m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw0(xq5 xq5Var, float f, g11 g11Var) {
        super(2, g11Var);
        this.n = xq5Var;
        this.m = f;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                rw0 rw0Var = new rw0((sw0) obj2, g11Var);
                rw0Var.m = ((Number) obj).floatValue();
                return rw0Var;
            default:
                return new rw0((xq5) obj2, this.m, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((rw0) create(Float.valueOf(((Number) obj).floatValue()), (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((rw0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objB;
        byte b = this.k;
        Object obj2 = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                sw0 sw0Var = (sw0) obj2;
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return new Float(Float.intBitsToFloat((int) (((c34) obj).a & 4294967295L)));
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                float f = this.m;
                Object objG = sw0Var.a.d.k.g(gm5.e);
                if (objG == null) {
                    objG = null;
                }
                o82 o82Var = (o82) objG;
                if (o82Var == null) {
                    rl2.c("Required value was null.");
                    bv1.t();
                    return null;
                }
                c34 c34Var = new c34((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
                this.l = true;
                obj = o82Var.invoke(c34Var, this);
                if (obj == e31Var) {
                    return e31Var;
                }
                return new Float(Float.intBitsToFloat((int) (((c34) obj).a & 4294967295L)));
            default:
                boolean z2 = this.l;
                nm6 nm6Var = nm6.a;
                if (!z2) {
                    et2.M(obj);
                    float f2 = this.m;
                    this.l = true;
                    ac acVar = ((xq5) obj2).c;
                    Object value = acVar.g.getValue();
                    Object objC = acVar.c(acVar.f(), f2, value);
                    boolean zBooleanValue = ((Boolean) acVar.d.A(objC)).booleanValue();
                    qu3 qu3Var = qu3.k;
                    if (zBooleanValue) {
                        objB = acVar.b(objC, qu3Var, new ob(acVar, f2, null), this);
                        if (objB != e31Var) {
                            objB = nm6Var;
                        }
                        if (objB != e31Var) {
                            objB = nm6Var;
                        }
                    } else {
                        objB = acVar.b(value, qu3Var, new ob(acVar, f2, null), this);
                        if (objB != e31Var) {
                            objB = nm6Var;
                        }
                        if (objB != e31Var) {
                            objB = nm6Var;
                        }
                    }
                    if (objB != e31Var) {
                        objB = nm6Var;
                    }
                    if (objB == e31Var) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw0(sw0 sw0Var, g11 g11Var) {
        super(2, g11Var);
        this.n = sw0Var;
    }
}
