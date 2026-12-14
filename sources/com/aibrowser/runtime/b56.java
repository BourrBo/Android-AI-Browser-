package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b56 extends z55 implements o82 {
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ d31 n;
    public final /* synthetic */ ys4 o;
    public final /* synthetic */ p82 p;
    public final /* synthetic */ k82 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b56(d31 d31Var, ys4 ys4Var, p82 p82Var, k82 k82Var, g11 g11Var) {
        super(2, g11Var);
        this.n = d31Var;
        this.o = ys4Var;
        this.p = p82Var;
        this.q = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        b56 b56Var = new b56(this.n, this.o, this.p, this.q, g11Var);
        b56Var.m = obj;
        return b56Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((b56) create((d36) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z = this.l;
        if (!z) {
            et2.M(obj);
            d36 d36Var = (d36) this.m;
            this.l = true;
            Object objH = f56.h(d36Var, this.n, this.o, this.p, this.q, this);
            e31 e31Var = e31.k;
            if (objH == e31Var) {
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
