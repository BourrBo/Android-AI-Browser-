package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp3 extends x26 implements p82 {
    public /* synthetic */ float k;
    public final /* synthetic */ k82 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp3(g11 g11Var, k82 k82Var) {
        super(3, g11Var);
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        yp3 yp3Var = new yp3((g11) obj3, this.l);
        yp3Var.k = fFloatValue;
        nm6 nm6Var = nm6.a;
        yp3Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        this.l.A(new Float(this.k));
        return nm6.a;
    }
}
