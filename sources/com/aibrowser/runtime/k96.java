package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k96 extends x26 implements p82 {
    public boolean k;
    public /* synthetic */ ys4 l;
    public /* synthetic */ long m;
    public final /* synthetic */ d31 n;
    public final /* synthetic */ ku3 o;
    public final /* synthetic */ gt3 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k96(d31 d31Var, ku3 ku3Var, gt3 gt3Var, g11 g11Var) {
        super(3, g11Var);
        this.n = d31Var;
        this.o = ku3Var;
        this.p = gt3Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j = ((c34) obj2).a;
        ku3 ku3Var = this.o;
        gt3 gt3Var = this.p;
        k96 k96Var = new k96(this.n, ku3Var, gt3Var, (g11) obj3);
        k96Var.l = (ys4) obj;
        k96Var.m = j;
        return k96Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        d31 d31Var = this.n;
        if (!z) {
            et2.M(obj);
            ys4 ys4Var = this.l;
            qp2.U(d31Var, null, null, new r66(this.o, this.m, this.p, (g11) null, (byte) 1), 3);
            this.k = true;
            obj = ys4Var.e(this);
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
        qp2.U(d31Var, null, null, new wu5(this.o, ((Boolean) obj).booleanValue(), this.p, null), 3);
        return nm6.a;
    }
}
