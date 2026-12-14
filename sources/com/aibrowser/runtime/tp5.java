package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tp5 extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ up5 l;
    public final /* synthetic */ xu m;
    public final /* synthetic */ boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp5(up5 up5Var, xu xuVar, boolean z, g11 g11Var) {
        super(1, g11Var);
        this.l = up5Var;
        this.m = xuVar;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((tp5) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new tp5(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z = this.k;
        if (z) {
            if (z) {
                et2.M(obj);
                return obj;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        o oVar = this.l.h;
        this.k = true;
        oVar.H();
        qs qsVar = (qs) oVar.l;
        boolean zBooleanValue = ((Boolean) ((mz4) oVar.o).k.getValue()).booleanValue();
        qsVar.getClass();
        Enum enumU = qsVar.u(new ps(qsVar, this.n, zBooleanValue, this.m, null), this);
        e31 e31Var = e31.k;
        return enumU == e31Var ? e31Var : enumU;
    }
}
