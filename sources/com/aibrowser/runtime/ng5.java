package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ng5 extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ og5 l;
    public final /* synthetic */ sg5 m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng5(og5 og5Var, sg5 sg5Var, long j, g11 g11Var) {
        super(1, g11Var);
        this.l = og5Var;
        this.m = sg5Var;
        this.n = j;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((ng5) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new ng5(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            this.k = true;
            Object objA = og5.a(this.l, this.m, this.n, 200, this);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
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
