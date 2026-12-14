package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p7 extends x26 implements o82 {
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ s7 m;
    public final /* synthetic */ xf5 n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(s7 s7Var, xf5 xf5Var, int i, g11 g11Var) {
        super(2, g11Var);
        this.m = s7Var;
        this.n = xf5Var;
        this.o = i;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        p7 p7Var = new p7(this.m, this.n, this.o, g11Var);
        p7Var.l = obj;
        return p7Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((p7) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object a65Var;
        boolean z = this.k;
        try {
            if (!z) {
                et2.M(obj);
                s7 s7Var = this.m;
                xf5 xf5Var = this.n;
                int i = this.o;
                eh0 eh0Var = s7Var.c;
                ux1 ux1Var = s7Var.d;
                String str = ux1Var.b;
                mf5 mf5Var = ux1Var.c;
                String str2 = ux1Var.e;
                ob5 ob5Var = ux1Var.g;
                this.l = null;
                this.k = true;
                za1 za1Var = ui1.a;
                obj = qp2.o0(qa1.m, new g41(xf5Var, str, i, eh0Var, mf5Var, str2, ob5Var, null), this);
                e31 e31Var = e31.k;
                if (obj == e31Var) {
                    return e31Var;
                }
            } else {
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            a65Var = (kz0) obj;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        return new b65(a65Var);
    }
}
