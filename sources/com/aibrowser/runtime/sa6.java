package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sa6 extends x26 implements p82 {
    public boolean k;
    public /* synthetic */ ys4 l;
    public /* synthetic */ long m;
    public final /* synthetic */ gt3 n;
    public final /* synthetic */ ra6 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa6(gt3 gt3Var, ra6 ra6Var, g11 g11Var) {
        super(3, g11Var);
        this.n = gt3Var;
        this.o = ra6Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j = ((c34) obj2).a;
        sa6 sa6Var = new sa6(this.n, this.o, (g11) obj3);
        sa6Var.l = (ys4) obj;
        sa6Var.m = j;
        return sa6Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            ys4 ys4Var = this.l;
            long j = this.m;
            gt3 gt3Var = this.n;
            if (gt3Var != null) {
                kj4 kj4Var = new kj4(ys4Var, this.o, j, gt3Var, (g11) null);
                this.k = true;
                Object objE = qp2.E(kj4Var, this);
                e31 e31Var = e31.k;
                if (objE == e31Var) {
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
