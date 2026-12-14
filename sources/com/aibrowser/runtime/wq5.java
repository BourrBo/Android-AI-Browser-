package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wq5 extends x26 implements q82 {
    public boolean k;
    public /* synthetic */ xb l;
    public /* synthetic */ yk3 m;
    public /* synthetic */ yq5 n;
    public final /* synthetic */ xq5 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ mz1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq5(xq5 xq5Var, float f, mz1 mz1Var, g11 g11Var) {
        super(4, g11Var);
        this.o = xq5Var;
        this.p = f;
        this.q = mz1Var;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        float f = this.p;
        mz1 mz1Var = this.q;
        wq5 wq5Var = new wq5(this.o, f, mz1Var, (g11) obj4);
        wq5Var.l = (xb) obj;
        wq5Var.m = (yk3) obj2;
        wq5Var.n = (yq5) obj3;
        return wq5Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            xb xbVar = this.l;
            float fD = this.m.d(this.n);
            if (!Float.isNaN(fD)) {
                j15 j15Var = new j15();
                xq5 xq5Var = this.o;
                float fG = Float.isNaN(xq5Var.c.i.g()) ? 0.0f : xq5Var.c.i.g();
                j15Var.k = fG;
                nb nbVar = new nb(xbVar, j15Var, (byte) 1);
                this.l = null;
                this.m = null;
                this.k = true;
                Object objG = hq2.g(fG, fD, this.p, this.q, nbVar, this);
                e31 e31Var = e31.k;
                if (objG == e31Var) {
                    return e31Var;
                }
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }
}
