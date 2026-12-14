package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class op5 extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ up5 l;
    public final /* synthetic */ char[] m;
    public final /* synthetic */ char[] n;
    public final /* synthetic */ xu o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op5(up5 up5Var, char[] cArr, char[] cArr2, xu xuVar, boolean z, g11 g11Var) {
        super(1, g11Var);
        this.l = up5Var;
        this.m = cArr;
        this.n = cArr2;
        this.o = xuVar;
        this.p = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((op5) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new op5(this.l, this.m, this.n, this.o, this.p, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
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
        Enum enumA = qsVar.a(new char[][]{this.m, this.n}, new as(qsVar, this.p, zBooleanValue, this.o, null), this);
        e31 e31Var = e31.k;
        return enumA == e31Var ? e31Var : enumA;
    }
}
