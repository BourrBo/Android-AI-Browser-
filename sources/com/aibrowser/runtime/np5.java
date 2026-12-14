package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class np5 extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ up5 l;
    public final /* synthetic */ char[] m;
    public final /* synthetic */ char[] n;
    public final /* synthetic */ char[] o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np5(up5 up5Var, char[] cArr, char[] cArr2, char[] cArr3, g11 g11Var) {
        super(1, g11Var);
        this.l = up5Var;
        this.m = cArr;
        this.n = cArr2;
        this.o = cArr3;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((np5) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new np5(this.l, this.m, this.n, this.o, g11Var);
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
        qs qsVar = (qs) oVar.l;
        qsVar.getClass();
        Enum enumA = qsVar.a(new char[][]{this.m, this.n, this.o}, new zr(qsVar, null, (byte) 0), this);
        e31 e31Var = e31.k;
        return enumA == e31Var ? e31Var : enumA;
    }
}
