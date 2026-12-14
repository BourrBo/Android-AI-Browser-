package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ka1 extends x26 implements o82 {
    public j15 k;
    public om l;
    public boolean m;
    public final /* synthetic */ float n;
    public final /* synthetic */ la1 o;
    public final /* synthetic */ ib3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka1(float f, la1 la1Var, ib3 ib3Var, g11 g11Var) {
        super(2, g11Var);
        this.n = f;
        this.o = la1Var;
        this.p = ib3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new ka1(this.n, this.o, this.p, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ka1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        float f;
        om omVar;
        j15 j15Var;
        om omVar2;
        boolean z = this.m;
        if (!z) {
            et2.M(obj);
            f = this.n;
            if (Math.abs(f) > 1.0f) {
                j15 j15Var2 = new j15();
                j15Var2.k = f;
                j15 j15Var3 = new j15();
                om omVarF = qp2.f(28, f);
                try {
                    la1 la1Var = this.o;
                    d91 d91Var = la1Var.a;
                    wb0 wb0Var = new wb0(j15Var3, this.p, j15Var2, la1Var, (byte) 5);
                    this.k = j15Var2;
                    this.l = omVarF;
                    this.m = true;
                    omVar = omVarF;
                    try {
                        Object objH = hq2.h(omVar, new c91(d91Var, t60.M, omVarF.l.getValue(), omVarF.m), Long.MIN_VALUE, wb0Var, this);
                        Object obj2 = e31.k;
                        if (objH != obj2) {
                            objH = nm6.a;
                        }
                        if (objH == obj2) {
                            return obj2;
                        }
                        j15Var = j15Var2;
                        f = j15Var.k;
                    } catch (CancellationException unused) {
                        j15Var = j15Var2;
                        omVar2 = omVar;
                        j15Var.k = ((Number) omVar2.k.b.A(omVar2.m)).floatValue();
                    }
                } catch (CancellationException unused2) {
                    omVar = omVarF;
                }
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            omVar2 = this.l;
            j15Var = this.k;
            try {
                et2.M(obj);
            } catch (CancellationException unused3) {
                j15Var.k = ((Number) omVar2.k.b.A(omVar2.m)).floatValue();
            }
            f = j15Var.k;
        }
        return new Float(f);
    }
}
