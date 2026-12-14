package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ob extends x26 implements q82 {
    public boolean k;
    public /* synthetic */ xb l;
    public /* synthetic */ yk3 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ac o;
    public final /* synthetic */ float p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(ac acVar, float f, g11 g11Var) {
        super(4, g11Var);
        this.o = acVar;
        this.p = f;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        ob obVar = new ob(this.o, this.p, (g11) obj4);
        obVar.l = (xb) obj;
        obVar.m = (yk3) obj2;
        obVar.n = obj3;
        return obVar.invokeSuspend(nm6.a);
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
                ac acVar = this.o;
                float fG = Float.isNaN(acVar.i.g()) ? 0.0f : acVar.i.g();
                j15Var.k = fG;
                mz1 mz1Var = ((xq5) acVar.c.l).b;
                nb nbVar = new nb(xbVar, j15Var, (byte) 0);
                this.l = null;
                this.m = null;
                this.k = true;
                Object objG = hq2.g(fG, fD, this.p, mz1Var, nbVar, this);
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
